package org.didiermej.logistic_fleet.vehicles.application.command.delete;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.vehicles.domain.port.VehicleRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteVehicleHandler implements RequestHandler<DeleteVehicleRequest, Void> {

    private final VehicleRepository vehicleRepository;

    @Override
    public Void handle(DeleteVehicleRequest request) {
        // TODO: Implement delete vehicle logic using vehicleRepository
        return null;
    }

    @Override
    public Class<DeleteVehicleRequest> getRequestType() {
        return DeleteVehicleRequest.class;
    }
}
