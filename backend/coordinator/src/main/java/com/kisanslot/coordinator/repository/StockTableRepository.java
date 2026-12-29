package com.kisanslot.coordinator.repository;

import com.kisanslot.coordinator.entity.StockId;
import com.kisanslot.coordinator.entity.StockTable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StockTableRepository extends JpaRepository<StockTable, StockId> {
    List<StockTable> findByCropId(String cropId);
    List<StockTable> findBySectorId(String sectorId);
}
