package com.kisanslot.coordinator.service;

import com.kisanslot.coordinator.dto.EarningProductionUpdateRequest;
import com.kisanslot.coordinator.dto.SlotTokenResponse;
import com.kisanslot.coordinator.entity.CropDetails;
import com.kisanslot.coordinator.entity.DailySectorAllocation;
import com.kisanslot.coordinator.entity.FarmerCropProduction;
import com.kisanslot.coordinator.entity.FarmerCropProductionId;
import com.kisanslot.coordinator.entity.FarmerEntry;
import com.kisanslot.coordinator.entity.SectorData;
import com.kisanslot.coordinator.entity.StockId;
import com.kisanslot.coordinator.entity.StockTable;
import com.kisanslot.coordinator.exception.ResourceNotFoundException;
import com.kisanslot.coordinator.repository.CropDetailsRepository;
import com.kisanslot.coordinator.repository.DailySectorAllocationRepository;
import com.kisanslot.coordinator.repository.FarmerCropProductionRepository;
import com.kisanslot.coordinator.repository.SectorDataRepository;
import com.kisanslot.coordinator.repository.StockTableRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CoordinatorService {

    private final SectorDataRepository sectorRepo;
    private final CropDetailsRepository cropRepo;
    private final StockTableRepository stockRepo;
    private final FarmerCropProductionRepository productionRepo;
    private final DailySectorAllocationRepository allocationRepo;

    // ===============================
    // 1. Sector Data Operations
    // ===============================

    public SectorData addSectorData(SectorData sectorData) {
        if (sectorData.getSectorId() == null || sectorData.getSectorId().isBlank()) {
            sectorData.setSectorId("SEC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        }
        if (sectorRepo.existsById(sectorData.getSectorId())) {
            throw new IllegalStateException("Sector already exists: " + sectorData.getSectorId());
        }
        if (sectorData.getFarmers() == null) {
            sectorData.setFarmers(new ArrayList<>());
        }
        return sectorRepo.save(sectorData);
    }

    public SectorData updateSectorData(String sectorId, SectorData updated) {
        SectorData existing = getSectorOrThrow(sectorId);
        existing.setMandiId(updated.getMandiId());
        existing.setLatitude(updated.getLatitude());
        existing.setLongitude(updated.getLongitude());
        existing.setAcceptanceRadius(updated.getAcceptanceRadius());
        existing.setThresholdFarmerCapacity(updated.getThresholdFarmerCapacity());
        if (updated.getFarmers() != null) {
            existing.setFarmers(updated.getFarmers());
        }
        return sectorRepo.save(existing);
    }

    public void removeSectorData(String sectorId) {
        SectorData existing = getSectorOrThrow(sectorId);
        sectorRepo.delete(existing);
    }

    public SectorData showSectorData(String sectorId) {
        return getSectorOrThrow(sectorId);
    }

    @Transactional
    public SectorData addFarmerToSector(String sectorId, String farmerId, String cropId) {
        SectorData sector = getSectorOrThrow(sectorId);
        if (!cropRepo.existsById(cropId)) {
            throw new ResourceNotFoundException("Crop not found: " + cropId);
        }

        List<FarmerEntry> farmers = sector.getFarmers();
        if (farmers == null) {
            farmers = new ArrayList<>();
        }

        boolean alreadyPresent = farmers.stream()
                .anyMatch(f -> f.getFarmerId().equals(farmerId) && f.getCropId().equals(cropId));
        if (alreadyPresent) {
            throw new IllegalStateException("Farmer " + farmerId + " with crop " + cropId + " is already in sector " + sectorId);
        }

        if (sector.getThresholdFarmerCapacity() != null && farmers.size() >= sector.getThresholdFarmerCapacity()) {
            throw new IllegalStateException("Sector " + sectorId + " has reached its farmer capacity threshold.");
        }

        farmers.add(new FarmerEntry(farmerId, cropId));
        sector.setFarmers(farmers);
        return sectorRepo.save(sector);
    }

    @Transactional
    public SectorData removeFarmerFromSector(String sectorId, String farmerId) {
        SectorData sector = getSectorOrThrow(sectorId);
        List<FarmerEntry> farmers = sector.getFarmers();
        if (farmers == null || farmers.stream().noneMatch(f -> f.getFarmerId().equals(farmerId))) {
            throw new ResourceNotFoundException("Farmer " + farmerId + " not found in sector " + sectorId);
        }

        farmers.removeIf(f -> f.getFarmerId().equals(farmerId));
        sector.setFarmers(farmers);
        return sectorRepo.save(sector);
    }

    @Transactional
    public SectorData updateSectorDataWithFarmer(String farmerId, String cropId) {
        if (!cropRepo.existsById(cropId)) {
            throw new ResourceNotFoundException("Crop not found: " + cropId);
        }

        List<SectorData> allSectors = sectorRepo.findAll();
        for (SectorData sector : allSectors) {
            List<FarmerEntry> farmers = sector.getFarmers();
            if (farmers == null) continue;

            for (FarmerEntry entry : farmers) {
                if (entry.getFarmerId().equals(farmerId)) {
                    entry.setCropId(cropId);
                    sector.setFarmers(farmers);
                    return sectorRepo.save(sector);
                }
            }
        }
        throw new ResourceNotFoundException("Farmer " + farmerId + " is not assigned to any sector.");
    }

    public SlotTokenResponse getSlotToken(String farmerId, String allocSectorId) {
        List<DailySectorAllocation> allocations = allocationRepo.findByAllocSectorId(allocSectorId);

        DailySectorAllocation match = allocations.stream()
                .filter(a -> a.getFarmerIds() != null && a.getFarmerIds().contains(farmerId))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No slot allocation found for farmer " + farmerId + " in sector " + allocSectorId));

        boolean relocated = !match.getOriginalSectorId().equals(match.getAllocSectorId());

        return SlotTokenResponse.builder()
                .allocationId(match.getAllocationId())
                .farmerId(farmerId)
                .cropId(match.getCropId())
                .originalSectorId(match.getOriginalSectorId())
                .allocSectorId(match.getAllocSectorId())
                .allocationDate(match.getAllocationDate())
                .allocatedQuantity(match.getAllocatedQuantity())
                .relocated(relocated)
                .build();
    }

    // ===============================
    // 2. Crop Details Operations
    // ===============================

    public CropDetails addCropDetails(CropDetails cropDetails) {
        if (cropDetails.getCropId() == null || cropDetails.getCropId().isBlank()) {
            cropDetails.setCropId("CROP-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase());
        }
        if (cropRepo.existsById(cropDetails.getCropId())) {
            throw new IllegalStateException("Crop already exists: " + cropDetails.getCropId());
        }
        return cropRepo.save(cropDetails);
    }

    public CropDetails updateCropDetails(String cropId, CropDetails updated) {
        CropDetails existing = cropRepo.findById(cropId)
                .orElseThrow(() -> new ResourceNotFoundException("Crop not found: " + cropId));

        existing.setCropName(updated.getCropName());
        existing.setCropType(updated.getCropType());
        existing.setSeason(updated.getSeason());
        existing.setShelfLife(updated.getShelfLife());
        existing.setPublicDemand(updated.getPublicDemand());
        existing.setExtraDetails(updated.getExtraDetails());
        return cropRepo.save(existing);
    }

    public List<CropDetails> showAllCrops() {
        return cropRepo.findAll();
    }

    public CropDetails showCropDetail(String cropId) {
        return cropRepo.findById(cropId)
                .orElseThrow(() -> new ResourceNotFoundException("Crop not found: " + cropId));
    }

    // ===============================
    // 3. Stock & Production Operations
    // ===============================

    @Transactional
    public FarmerCropProduction updateEarningFarmerCropProduction(String farmerId, EarningProductionUpdateRequest req) {
        FarmerCropProductionId id = new FarmerCropProductionId(farmerId, req.getCropId(), req.getSeasonName());
        FarmerCropProduction production = productionRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Production record not found for farmer=" + farmerId
                                + ", crop=" + req.getCropId() + ", season=" + req.getSeasonName()));

        production.setActualQuantity(req.getActualQuantity());
        if (req.getHarvesting() != null) {
            production.setHarvesting(req.getHarvesting());
        }
        FarmerCropProduction saved = productionRepo.save(production);

        // Optional: sync stock_table if sectorId is provided in request
        if (req.getSectorId() != null && !req.getSectorId().isBlank()) {
            StockId stockId = new StockId(req.getSectorId(), req.getCropId());
            stockRepo.findById(stockId).ifPresent(stock -> {
                stock.setAvailStock(stock.getAvailStock() + Math.round(req.getActualQuantity()));
                stockRepo.save(stock);
            });
        }

        return saved;
    }

    public List<StockTable> getStockByCropId(String cropId) {
        List<StockTable> stocks = stockRepo.findByCropId(cropId);
        if (stocks.isEmpty()) {
            throw new ResourceNotFoundException("No stock records found for crop: " + cropId);
        }
        return stocks;
    }

    public List<StockTable> showAllStockData() {
        return stockRepo.findAll();
    }

    // ===============================
    // Helper
    // ===============================

    private SectorData getSectorOrThrow(String sectorId) {
        return sectorRepo.findById(sectorId)
                .orElseThrow(() -> new ResourceNotFoundException("Sector not found: " + sectorId));
    }
}