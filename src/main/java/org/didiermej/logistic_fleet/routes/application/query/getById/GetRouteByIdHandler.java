package org.didiermej.logistic_fleet.routes.application.query.getById;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.routes.domain.entity.Route;
import org.didiermej.logistic_fleet.routes.domain.exception.RouteNotFoundException;
import org.didiermej.logistic_fleet.routes.domain.port.RouteRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetRouteByIdHandler implements RequestHandler<GetRouteByIdRequest, GetRouteByIdResponse> {

    private final RouteRepository routeRepository;

    @Override
    public GetRouteByIdResponse handle(GetRouteByIdRequest request) {
        Route route = routeRepository.findById(request.getIdRoute())
                .orElseThrow(() -> new RouteNotFoundException(request.getIdRoute()));

        return GetRouteByIdResponse.builder()
                .route(route)
                .build();
    }

    @Override
    public Class<GetRouteByIdRequest> getRequestType() {
        return GetRouteByIdRequest.class;
    }
}
