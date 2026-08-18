package org.didiermej.logistic_fleet.routes.application.command.update;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;
import org.didiermej.logistic_fleet.routes.domain.enums.RouteStatus;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UpdateRouteRequest implements Request<UpdateRouteResponse> {
    private Integer idRoute;
    private String origin;
    private String destination;
    private Double distance;
    private Double fuelConsumed;
    private LocalDate travelDate;
    private RouteStatus routeStatus;
    private Integer idVehicle;
    private Integer idDriver;
}
