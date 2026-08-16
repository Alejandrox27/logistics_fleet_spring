package org.didiermej.logistic_fleet.vehicles.application.query.getMaintenancesFromVehicle;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.vehicles.domain.entity.Maintenance;
import org.didiermej.logistic_fleet.vehicles.domain.port.MaintenanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetMaintenancesHandler implements RequestHandler<GetMaintenancesRequest, GetMaintenancesResponse> {

    private final MaintenanceRepository maintenanceRepository;

    @Override
    public GetMaintenancesResponse handle(GetMaintenancesRequest request) {
        List<Maintenance> maintenanceList = maintenanceRepository.findByVehicleId(request.getVehicleId());

        return GetMaintenancesResponse.builder()
                .maintenances(maintenanceList)
                .build();
    }

    @Override
    public Class<GetMaintenancesRequest> getRequestType() {
        return GetMaintenancesRequest.class;
    }
}
