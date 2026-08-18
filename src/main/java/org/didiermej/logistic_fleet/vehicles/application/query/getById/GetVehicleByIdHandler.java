package org.didiermej.logistic_fleet.vehicles.application.query.getById;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.vehicles.domain.entity.Vehicle;
import org.didiermej.logistic_fleet.vehicles.domain.exception.VehicleNotFoundException;
import org.didiermej.logistic_fleet.vehicles.domain.port.VehicleRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetVehicleByIdHandler implements RequestHandler<GetVehicleByIdRequest, GetVehicleByIdResponse> {

    private final VehicleRepository vehicleRepository;

    @Override
    public GetVehicleByIdResponse handle(GetVehicleByIdRequest request) {
        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId()).
                orElseThrow(() -> new VehicleNotFoundException(request.getVehicleId()));

        return GetVehicleByIdResponse.builder()
                .vehicle(vehicle)
                .build();
    }

    @Override
    public Class<GetVehicleByIdRequest> getRequestType() {
        return GetVehicleByIdRequest.class;
    }
}
