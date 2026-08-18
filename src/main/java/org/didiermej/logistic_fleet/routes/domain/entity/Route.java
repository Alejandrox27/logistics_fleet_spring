package org.didiermej.logistic_fleet.routes.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.drivers.domain.entity.Driver;
import org.didiermej.logistic_fleet.routes.domain.enums.RouteStatus;
import org.didiermej.logistic_fleet.vehicles.domain.entity.Vehicle;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Route {
    private Integer idRoute;
    private String origin;
    private String destination;
    private Double distance;
    private Double fuelConsumed;
    private LocalDate travelDate;
    private RouteStatus routeStatus;
    private Vehicle vehicle;
    private Driver driver;

}
