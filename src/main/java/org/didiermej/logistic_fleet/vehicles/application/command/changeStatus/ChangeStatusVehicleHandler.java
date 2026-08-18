package org.didiermej.logistic_fleet.vehicles.application.command.changeStatus;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.vehicles.domain.entity.Vehicle;
import org.didiermej.logistic_fleet.vehicles.domain.exception.VehicleNotFoundException;
import org.didiermej.logistic_fleet.vehicles.domain.port.VehicleRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ChangeStatusVehicleHandler implements RequestHandler<ChangeStatusVehicleRequest, ChangeStatusVehicleResponse> {
    private final VehicleRepository vehicleRepository;

    @Override
    public ChangeStatusVehicleResponse handle(ChangeStatusVehicleRequest request) {
        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId())
                .orElseThrow(() -> new VehicleNotFoundException(request.getVehicleId()));

        vehicle.setStatus(request.getVehicleStatus());

        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        return ChangeStatusVehicleResponse.builder()
                .vehicle(savedVehicle)
                .build();
    }

    @Override
    public Class<ChangeStatusVehicleRequest> getRequestType() {
        return ChangeStatusVehicleRequest.class;
    }
}
