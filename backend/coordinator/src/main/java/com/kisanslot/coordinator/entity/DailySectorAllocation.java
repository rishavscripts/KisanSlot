package com.kisanslot.coordinator.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "daily_sector_allocation_data")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DailySectorAllocation {

    @Id
    @Column(name = "allocation_id", length = 64)
    private String allocationId;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "farmer_ids", columnDefinition = "jsonb", nullable = false)
    @Builder.Default
    private List<String> farmerIds = new ArrayList<>();

    @Column(name = "crop_id", nullable = false, length = 64)
    private String cropId;

    @Column(name = "original_sector_id", nullable = false, length = 64)
    private String originalSectorId;

    @Column(name = "alloc_sector_id", nullable = false, length = 64)
    private String allocSectorId;

    @Column(name = "allocation_date", nullable = false)
    private LocalDate allocationDate;

    @Column(name = "allocated_quantity", nullable = false)
    private Double allocatedQuantity;
}
