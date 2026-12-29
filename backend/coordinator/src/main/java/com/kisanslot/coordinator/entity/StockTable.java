package com.kisanslot.coordinator.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "stock_table")
@IdClass(StockId.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StockTable {

    @Id
    @Column(name = "sector_id", length = 64)
    private String sectorId;

    @Id
    @Column(name = "crop_id", length = 64)
    private String cropId;

    @Column(name = "avail_stock", nullable = false)
    private Long availStock;

    @Column(name = "s_shelf_life", nullable = false)
    private LocalDate startShelfLife;

    @Column(name = "e_shelf_life", nullable = false)
    private LocalDate endShelfLife;
}
