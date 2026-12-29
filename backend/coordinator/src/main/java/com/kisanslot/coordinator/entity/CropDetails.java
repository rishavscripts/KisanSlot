package com.kisanslot.coordinator.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "crop_details_data")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CropDetails {

    @Id
    @Column(name = "crop_id", length = 64)
    private String cropId;

    @Column(name = "crop_name", nullable = false, length = 100)
    private String cropName;

    @Column(name = "crop_type", nullable = false, length = 50)
    private String cropType;

    @Column(name = "season", nullable = false, length = 50)
    private String season;

    @Column(name = "shelf_life", nullable = false)
    private Long shelfLife;

    @Column(name = "public_demand", nullable = false)
    private Long publicDemand;

    @Column(name = "extra_details", columnDefinition = "TEXT")
    private String extraDetails;
}