package org.didiermej.logistic_fleet.vehicles.application.query.getById;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.vehicles.domain.port.VehicleRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetVehicleByIdHandler implements RequestHandler<GetVehicleByIdRequest, GetVehicleByIdResponse> {

    private final VehicleRepository vehicleRepository;

    @Override
    public GetVehicleByIdResponse handle(GetVehicleByIdRequest request) {
        // TODO: Implement get vehicle by id logic using vehicleRepository
        return null;
    }

    @Override
    public Class<GetVehicleByIdRequest> getRequestType() {
        return GetVehicleByIdRequest.class;
    }
}
