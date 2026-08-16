package org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.maintenances.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MonthlyMaintenanceCostDto {
    private Integer idVehicle;
    private String numberPlate;
    private String brand;
    private LocalDate month;
    private Double totalCost;
    private Long totalMaintenances;
    private String costAlert;
}
