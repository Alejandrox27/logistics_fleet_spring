package org.didiermej.logistic_fleet.routes.application.command.completeRoute;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CompleteRouteRequest implements Request<Void> {
    private Integer idRoute;
    private Double fuelConsumed;
    private Double distance;
}
