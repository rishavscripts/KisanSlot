package com.kisanslot.coordinator.repository;

import com.kisanslot.coordinator.entity.FarmerCropProduction;
import com.kisanslot.coordinator.entity.FarmerCropProductionId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FarmerCropProductionRepository extends JpaRepository<FarmerCropProduction, FarmerCropProductionId> {
    List<FarmerCropProduction> findByFarmerId(String farmerId);
}
