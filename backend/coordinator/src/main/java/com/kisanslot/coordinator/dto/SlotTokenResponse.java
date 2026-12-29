package com.kisanslot.coordinator.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SlotTokenResponse {
    private String allocationId;
    private String farmerId;
    private String cropId;
    private String originalSectorId;
    private String allocSectorId;
    private LocalDate allocationDate;
    private Double allocatedQuantity;
    private boolean relocated;
}