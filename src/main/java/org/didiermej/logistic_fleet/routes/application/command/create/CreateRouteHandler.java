package org.didiermej.logistic_fleet.routes.application.command.create;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.routes.domain.port.RouteRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateRouteHandler implements RequestHandler<CreateRouteRequest, Void> {

    private final RouteRepository routeRepository;

    @Override
    public Void handle(CreateRouteRequest request) {
        routeRepository.createRoute(
                request.getOrigin(),
                request.getDestination(),
                request.getIdVehicle(),
                request.getIdDriver(),
                request.getTravelDate(),
                request.getDistance()
        );
        return null;
    }

    @Override
    public Class<CreateRouteRequest> getRequestType() {
        return CreateRouteRequest.class;
    }
}
