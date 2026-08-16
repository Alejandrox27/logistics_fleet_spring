package org.didiermej.logistic_fleet.vehicles.application.query.getByPlate;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.vehicles.domain.port.VehicleRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetVehicleByPlateHandler implements RequestHandler<GetVehicleByPlateRequest, GetVehicleByPlateResponse> {

    private final VehicleRepository vehicleRepository;

    @Override
    public GetVehicleByPlateResponse handle(GetVehicleByPlateRequest request) {
        // TODO: Implement get vehicle by plate logic using vehicleRepository
        return null;
    }

    @Override
    public Class<GetVehicleByPlateRequest> getRequestType() {
        return GetVehicleByPlateRequest.class;
    }
}
