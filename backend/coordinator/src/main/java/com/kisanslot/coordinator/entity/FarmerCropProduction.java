package com.kisanslot.coordinator.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "farmer_crop_production")
@IdClass(FarmerCropProductionId.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FarmerCropProduction {

    @Id
    @Column(name = "farmer_id", length = 64)
    private String farmerId;

    @Id
    @Column(name = "crop_id", length = 64)
    private String cropId;

    @Id
    @Column(name = "season_name", length = 50)
    private String seasonName;

    @Column(name = "expected_quantity", nullable = false)
    private Double expectedQuantity;

    @Column(name = "actual_quantity", nullable = false)
    private Double actualQuantity;

    @Column(name = "harvesting", nullable = false)
    private Boolean harvesting;
}
