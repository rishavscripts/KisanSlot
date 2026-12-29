package com.kisanslot.coordinator.repository;

import com.kisanslot.coordinator.entity.DailySectorAllocation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DailySectorAllocationRepository extends JpaRepository<DailySectorAllocation, String> {
    List<DailySectorAllocation> findByAllocSectorId(String allocSectorId);
}