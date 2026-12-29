package com.kisanslot.coordinator.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class EarningProductionUpdateRequest {
    @NotBlank(message = "cropId is required")
    private String cropId;

    @NotBlank(message = "seasonName is required")
    private String seasonName;

    @NotNull(message = "actualQuantity is required")
    @PositiveOrZero(message = "actualQuantity cannot be negative")
    private Double actualQuantity;

    private Boolean harvesting;

    // Optional: if provided, also updates stock_table for this sector & crop
    private String sectorId;
}