package com.kisanslot.coordinator.controller;

import com.kisanslot.coordinator.dto.ApiMessageResponse;
import com.kisanslot.coordinator.dto.EarningProductionUpdateRequest;
import com.kisanslot.coordinator.dto.SlotTokenResponse;
import com.kisanslot.coordinator.entity.CropDetails;
import com.kisanslot.coordinator.entity.FarmerCropProduction;
import com.kisanslot.coordinator.entity.SectorData;
import com.kisanslot.coordinator.entity.StockTable;
import com.kisanslot.coordinator.service.CoordinatorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/crdrm")
@RequiredArgsConstructor
public class CoordinatorController {

    private final CoordinatorService coordinatorService;

    // 1. Sector Data Endpoints

    @PostMapping("/add-sector-data")
    public ResponseEntity<SectorData> addSectorData(@RequestBody SectorData sectorData) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(coordinatorService.addSectorData(sectorData));
    }

    @PutMapping("/update-sector-data/{sector_id}")
    public ResponseEntity<SectorData> updateSectorData(
            @PathVariable("sector_id") String sectorId,
            @RequestBody SectorData sectorData) {
        return ResponseEntity.ok(coordinatorService.updateSectorData(sectorId, sectorData));
    }

    @DeleteMapping("/remove-sector-data/{sector_id}")
    public ResponseEntity<ApiMessageResponse> removeSectorData(
            @PathVariable("sector_id") String sectorId) {
        coordinatorService.removeSectorData(sectorId);
        return ResponseEntity.ok(new ApiMessageResponse("Sector removed: " + sectorId));
    }

    @GetMapping("/show-sector-data/{sector_id}")
    public ResponseEntity<SectorData> showSectorData(
            @PathVariable("sector_id") String sectorId) {
        return ResponseEntity.ok(coordinatorService.showSectorData(sectorId));
    }

    @PostMapping("/add-farmer-to-sector/{sector_id}/{farmer_id}/{crop_id}")
    public ResponseEntity<SectorData> addFarmerToSector(
            @PathVariable("sector_id") String sectorId,
            @PathVariable("farmer_id") String farmerId,
            @PathVariable("crop_id") String cropId) {
        return ResponseEntity.ok(coordinatorService.addFarmerToSector(sectorId, farmerId, cropId));
    }

    @DeleteMapping("/remove-farmer-to-sector/{sector_id}/{farmer_id}")
    public ResponseEntity<SectorData> removeFarmerFromSector(
            @PathVariable("sector_id") String sectorId,
            @PathVariable("farmer_id") String farmerId) {
        return ResponseEntity.ok(coordinatorService.removeFarmerFromSector(sectorId, farmerId));
    }

    @PutMapping("/update-sector-data-with-farmer/{farmer_id}/{crop_id}")
    public ResponseEntity<SectorData> updateSectorDataWithFarmer(
            @PathVariable("farmer_id") String farmerId,
            @PathVariable("crop_id") String cropId) {
        return ResponseEntity.ok(coordinatorService.updateSectorDataWithFarmer(farmerId, cropId));
    }

    @GetMapping("/get-slot-token/{farmer_id}/{alloc_sec_id}")
    public ResponseEntity<SlotTokenResponse> getSlotToken(
            @PathVariable("farmer_id") String farmerId,
            @PathVariable("alloc_sec_id") String allocSectorId) {
        return ResponseEntity.ok(coordinatorService.getSlotToken(farmerId, allocSectorId));
    }

    // 2. Crop Details Endpoints

    @PostMapping("/add-crop-details")
    public ResponseEntity<CropDetails> addCropDetails(@RequestBody CropDetails cropDetails) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(coordinatorService.addCropDetails(cropDetails));
    }

    @PutMapping("/update-crop-details/{crop_id}")
    public ResponseEntity<CropDetails> updateCropDetails(
            @PathVariable("crop_id") String cropId,
            @RequestBody CropDetails cropDetails) {
        return ResponseEntity.ok(coordinatorService.updateCropDetails(cropId, cropDetails));
    }

    @GetMapping("/show-crops-details")
    public ResponseEntity<List<CropDetails>> showAllCrops() {
        return ResponseEntity.ok(coordinatorService.showAllCrops());
    }

    @GetMapping("/show-crop-detail/{crop_id}")
    public ResponseEntity<CropDetails> showCropDetail(
            @PathVariable("crop_id") String cropId) {
        return ResponseEntity.ok(coordinatorService.showCropDetail(cropId));
    }

    // 3. Stock & Production Endpoints

    @PutMapping("/update-earning-farmer-crop-production/{farmer_id}")
    public ResponseEntity<FarmerCropProduction> updateEarningFarmerCropProduction(
            @PathVariable("farmer_id") String farmerId,
            @Valid @RequestBody EarningProductionUpdateRequest request) {
        return ResponseEntity.ok(
                coordinatorService.updateEarningFarmerCropProduction(farmerId, request));
    }

    @GetMapping({"/get-stock-data/{crop_id}", "/show-stock-data-of-a-crop/{crop_id}"})
    public ResponseEntity<List<StockTable>> getStockByCropId(
            @PathVariable("crop_id") String cropId) {
        return ResponseEntity.ok(coordinatorService.getStockByCropId(cropId));
    }

    @GetMapping("/show-stock-data-crops")
    public ResponseEntity<List<StockTable>> showAllStockData() {
        return ResponseEntity.ok(coordinatorService.showAllStockData());
    }
}