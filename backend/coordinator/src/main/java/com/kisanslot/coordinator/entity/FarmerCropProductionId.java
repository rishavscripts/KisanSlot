package com.kisanslot.coordinator.entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FarmerCropProductionId implements Serializable {
    private String farmerId;
    private String cropId;
    private String seasonName;
}
