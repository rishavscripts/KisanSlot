package com.kisanslot.coordinator.entity;

import lombok.*;
import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StockId implements Serializable {
    private String sectorId;
    private String cropId;
}