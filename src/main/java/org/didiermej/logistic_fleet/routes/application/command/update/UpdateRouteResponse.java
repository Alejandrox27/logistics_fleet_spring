package org.didiermej.logistic_fleet.routes.application.command.update;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.routes.domain.entity.Route;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UpdateRouteResponse {
    private Route route;
}
