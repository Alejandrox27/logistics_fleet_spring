package org.didiermej.logistic_fleet.vehicles.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MonthlyMaintenanceCost {
    private Integer idVehicle;

    private String numberPlate;

    private String brand;

    private LocalDate month;

    private Double totalCost;

    private Long totalMaintenances;

    private String costAlert;
}
