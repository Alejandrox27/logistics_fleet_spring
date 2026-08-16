package org.didiermej.logistic_fleet.vehicles.application.command.update;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.vehicles.domain.entity.Vehicle;
import org.didiermej.logistic_fleet.vehicles.domain.exception.VehicleNotFoundException;
import org.didiermej.logistic_fleet.vehicles.domain.port.VehicleRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateVehicleHandler implements RequestHandler<UpdateVehicleRequest, UpdateVehicleResponse> {

    private final VehicleRepository vehicleRepository;

    @Override
    public UpdateVehicleResponse handle(UpdateVehicleRequest request) {
        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId())
                .orElseThrow(() -> new VehicleNotFoundException(request.getVehicleId()));

        vehicle.setNumberPlate(request.getNumberPlate());
        vehicle.setBrand(request.getBrand());
        vehicle.setModel(request.getModel());
        vehicle.setLoadCapacity(request.getLoadCapacity());
        vehicle.setMileage(request.getMileage());
        vehicle.setAxles(request.getAxles());
        vehicle.setFuelType(request.getFuelType());
        vehicle.setStatus(request.getStatus());

        Vehicle updatedVehicle = vehicleRepository.save(vehicle);

        return UpdateVehicleResponse.builder()
                .vehicle(updatedVehicle)
                .build();
    }

    @Override
    public Class<UpdateVehicleRequest> getRequestType() {
        return UpdateVehicleRequest.class;
    }
}
