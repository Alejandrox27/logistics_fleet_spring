package org.didiermej.logistic_fleet.routes.infrastructure.api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.drivers.infrastructure.api.dto.response.DriverDto;
import org.didiermej.logistic_fleet.routes.domain.enums.RouteStatus;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.vehicles.response.VehicleDto;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RouteDto {
    private Integer idRoute;
    private String origin;
    private String destination;
    private Double distance;
    private Double fuelConsumed;
    private LocalDate travelDate;
    private RouteStatus routeStatus;
    private VehicleDto vehicle;
    private DriverDto driver;
}
