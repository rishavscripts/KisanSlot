package com.kisanslot.coordinator.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "sector_data")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SectorData {

    @Id
    @Column(name = "sector_id", length = 64)
    private String sectorId;

    @Column(name = "mandi_id", nullable = false, length = 64)
    private String mandiId;

    @Column(name = "latitude", nullable = false)
    private Double latitude;

    @Column(name = "longitude", nullable = false)
    private Double longitude;

    @Column(name = "acceptance_radius", nullable = false)
    private Double acceptanceRadius;

    @Column(name = "threshold_farmer_capacity")
    private Integer thresholdFarmerCapacity;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "farmers", columnDefinition = "jsonb", nullable = false)
    @Builder.Default
    private List<FarmerEntry> farmers = new ArrayList<>();
}
