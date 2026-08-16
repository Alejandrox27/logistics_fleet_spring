package org.didiermej.logistic_fleet.vehicles.application.command.update;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.vehicles.domain.port.VehicleRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateVehicleHandler implements RequestHandler<UpdateVehicleRequest, UpdateVehicleResponse> {

    private final VehicleRepository vehicleRepository;

    @Override
    public UpdateVehicleResponse handle(UpdateVehicleRequest request) {
        // TODO: Implement update vehicle logic using vehicleRepository
        return null;
    }

    @Override
    public Class<UpdateVehicleRequest> getRequestType() {
        return UpdateVehicleRequest.class;
    }
}
