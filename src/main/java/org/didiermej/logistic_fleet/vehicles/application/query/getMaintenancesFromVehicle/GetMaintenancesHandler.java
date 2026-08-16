package org.didiermej.logistic_fleet.vehicles.application.query.getMaintenancesFromVehicle;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.vehicles.domain.port.MaintenanceRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetMaintenancesHandler implements RequestHandler<GetMaintenancesRequest, GetMaintenancesResponse> {

    private final MaintenanceRepository maintenanceRepository;

    @Override
    public GetMaintenancesResponse handle(GetMaintenancesRequest request) {
        // TODO: Implement get maintenances by vehicle id using maintenanceRepository
        return null;
    }

    @Override
    public Class<GetMaintenancesRequest> getRequestType() {
        return GetMaintenancesRequest.class;
    }
}
