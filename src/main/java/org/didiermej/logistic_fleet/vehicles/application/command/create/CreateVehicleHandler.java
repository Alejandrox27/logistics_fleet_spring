package org.didiermej.logistic_fleet.vehicles.application.command.create;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.vehicles.domain.port.VehicleRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateVehicleHandler implements RequestHandler<CreateVehicleRequest, CreateVehicleResponse> {

    private final VehicleRepository vehicleRepository;

    @Override
    public CreateVehicleResponse handle(CreateVehicleRequest request) {
        // TODO: Implement logic to create a vehicle using vehicleRepository
        return null;
    }

    @Override
    public Class<CreateVehicleRequest> getRequestType() {
        return CreateVehicleRequest.class;
    }
}
