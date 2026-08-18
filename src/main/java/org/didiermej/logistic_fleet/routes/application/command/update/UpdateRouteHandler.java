package org.didiermej.logistic_fleet.routes.application.command.update;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.drivers.domain.entity.Driver;
import org.didiermej.logistic_fleet.drivers.domain.exception.DriverNotFoundException;
import org.didiermej.logistic_fleet.drivers.domain.port.DriverRepository;
import org.didiermej.logistic_fleet.routes.domain.entity.Route;
import org.didiermej.logistic_fleet.routes.domain.exception.RouteNotFoundException;
import org.didiermej.logistic_fleet.routes.domain.port.RouteRepository;
import org.didiermej.logistic_fleet.vehicles.domain.entity.Vehicle;
import org.didiermej.logistic_fleet.vehicles.domain.exception.VehicleNotFoundException;
import org.didiermej.logistic_fleet.vehicles.domain.port.VehicleRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateRouteHandler implements RequestHandler<UpdateRouteRequest, UpdateRouteResponse> {

    private final RouteRepository routeRepository;
    private final DriverRepository driverRepository;
    private final VehicleRepository vehicleRepository;

    @Override
    public UpdateRouteResponse handle(UpdateRouteRequest request) {
        Route route = routeRepository.findById(request.getIdRoute())
                .orElseThrow(() -> new RouteNotFoundException(request.getIdRoute()));

        Driver driver = driverRepository.findById(request.getIdDriver())
                .orElseThrow(() -> new DriverNotFoundException(request.getIdDriver()));

        Vehicle vehicle = vehicleRepository.findById(request.getIdVehicle())
                .orElseThrow(() -> new VehicleNotFoundException(request.getIdVehicle()));

        route.setOrigin(request.getOrigin());
        route.setDestination(request.getDestination());
        route.setDistance(request.getDistance());
        route.setFuelConsumed(request.getFuelConsumed());
        route.setTravelDate(request.getTravelDate());
        route.setRouteStatus(request.getRouteStatus());
        route.setVehicle(vehicle);
        route.setDriver(driver);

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
