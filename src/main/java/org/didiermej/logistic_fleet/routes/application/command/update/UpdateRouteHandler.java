package org.didiermej.logistic_fleet.routes.application.command.update;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.routes.domain.entity.Route;
import org.didiermej.logistic_fleet.routes.domain.exception.RouteNotFoundException;
import org.didiermej.logistic_fleet.routes.domain.port.RouteRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateRouteHandler implements RequestHandler<UpdateRouteRequest, UpdateRouteResponse> {

    private final RouteRepository routeRepository;

    @Override
    public UpdateRouteResponse handle(UpdateRouteRequest request) {
        Route route = routeRepository.findById(request.getIdRoute())
                .orElseThrow(() -> new RouteNotFoundException(request.getIdRoute()));

        route.setOrigin(request.getOrigin());
        route.setDestination(request.getDestination());
        route.setDistance(request.getDistance());
        route.setFuelConsumed(request.getFuelConsumed());
        route.setTravelDate(request.getTravelDate());
        route.setRouteStatus(request.getRouteStatus());
        route.setIdVehicle(request.getIdVehicle());
        route.setIdDriver(request.getIdDriver());

        Route updatedRoute = routeRepository.update(route);

        return UpdateRouteResponse.builder()
                .route(updatedRoute)
                .build();
    }

    @Override
    public Class<UpdateRouteRequest> getRequestType() {
        return UpdateRouteRequest.class;
    }
}
