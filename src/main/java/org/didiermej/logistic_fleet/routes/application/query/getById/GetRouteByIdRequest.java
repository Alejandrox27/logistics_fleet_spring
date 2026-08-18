package org.didiermej.logistic_fleet.routes.application.query.getById;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetRouteByIdRequest implements Request<GetRouteByIdResponse> {
    private Integer idRoute;
}
