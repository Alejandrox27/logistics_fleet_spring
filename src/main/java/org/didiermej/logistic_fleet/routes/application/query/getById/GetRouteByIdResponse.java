package org.didiermej.logistic_fleet.routes.application.query.getById;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.routes.domain.entity.Route;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetRouteByIdResponse {
    private Route route;
}
