package org.didiermej.logistic_fleet.vehicles.application.command.create;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.vehicles.domain.entity.Vehicle;
import org.didiermej.logistic_fleet.vehicles.domain.port.VehicleRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateVehicleHandler implements RequestHandler<CreateVehicleRequest, CreateVehicleResponse> {

    private final VehicleRepository vehicleRepository;

    @Override
    public CreateVehicleResponse handle(CreateVehicleRequest request) {
        Vehicle vehicle = Vehicle.builder()
                .numberPlate(request.getNumberPlate())
                .brand(request.getBrand())
                .model(request.getModel())
                .loadCapacity(request.getLoadCapacity())
                .mileage(request.getMileage())
                .axles(request.getAxles())
                .fuelType(request.getFuelType())
                .status(request.getStatus())
                .build();

        Vehicle savedVehicle =vehicleRepository.save(vehicle);

        return CreateVehicleResponse.builder()
                .vehicle(savedVehicle)
                .build();
    }

    @Override
    public Class<CreateVehicleRequest> getRequestType() {
        return CreateVehicleRequest.class;
    }
}
