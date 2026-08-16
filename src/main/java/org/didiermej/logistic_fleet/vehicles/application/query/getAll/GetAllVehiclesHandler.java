package org.didiermej.logistic_fleet.vehicles.application.query.getAll;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.vehicles.domain.port.VehicleRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetAllVehiclesHandler implements RequestHandler<GetAllVehiclesRequest, GetAllVehiclesResponse> {

    private final VehicleRepository vehicleRepository;

    @Override
    public GetAllVehiclesResponse handle(GetAllVehiclesRequest request) {
        // TODO: Implement get all vehicles logic using vehicleRepository
        return null;
    }

    @Override
    public Class<GetAllVehiclesRequest> getRequestType() {
        return GetAllVehiclesRequest.class;
    }
}
