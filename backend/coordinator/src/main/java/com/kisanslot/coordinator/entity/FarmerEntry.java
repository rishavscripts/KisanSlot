package com.kisanslot.coordinator.entity;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FarmerEntry {
    @JsonProperty("farmer_id")
    private String farmerId;

    @JsonProperty("crop_id")
    private String cropId;
}