package org.didiermej.logistic_fleet.vehicles.application.query.getByPlate;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.vehicles.domain.entity.Vehicle;
import org.didiermej.logistic_fleet.vehicles.domain.exception.VehicleNotFoundException;
import org.didiermej.logistic_fleet.vehicles.domain.port.VehicleRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetVehicleByPlateHandler implements RequestHandler<GetVehicleByPlateRequest, GetVehicleByPlateResponse> {

    private final VehicleRepository vehicleRepository;

    @Override
    public GetVehicleByPlateResponse handle(GetVehicleByPlateRequest request) {
        Vehicle vehicle = vehicleRepository.findByNumberPlate(request.getNumberPlate())
                .orElseThrow(() -> new VehicleNotFoundException(request.getNumberPlate()));

        return GetVehicleByPlateResponse.builder()
                .vehicle(vehicle)
                .build();
    }

    @Override
    public Class<GetVehicleByPlateRequest> getRequestType() {
        return GetVehicleByPlateRequest.class;
    }
}
