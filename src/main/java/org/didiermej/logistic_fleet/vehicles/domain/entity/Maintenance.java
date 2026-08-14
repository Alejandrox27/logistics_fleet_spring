package org.didiermej.logistic_fleet.vehicles.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Maintenance {
    private Integer idMaintenance;
    private Integer idVehicle;
    private BigDecimal cost;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
}
