package org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.maintenances.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MaintenanceDto {
    private Integer idMaintenance;
    private Integer idVehicle;
    private Double cost;
    private String description;
    private LocalDate date;
}
