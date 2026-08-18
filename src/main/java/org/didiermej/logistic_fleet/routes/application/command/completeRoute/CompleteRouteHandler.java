package org.didiermej.logistic_fleet.routes.application.command.completeRoute;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.routes.domain.port.RouteRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CompleteRouteHandler implements RequestHandler<CompleteRouteRequest, Void> {

    private final RouteRepository routeRepository;

    @Override
    public Void handle(CompleteRouteRequest request) {
        routeRepository.completeRoute(
                request.getIdRoute(),
                request.getFuelConsumed(),
                request.getDistance()
        );
        return null;
    }

    @Override
    public Class<CompleteRouteRequest> getRequestType() {
        return CompleteRouteRequest.class;
    }
}
