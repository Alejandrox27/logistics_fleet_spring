package org.didiermej.logistic_fleet.vehicles.application.command.finishMaintenance;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.vehicles.domain.port.MaintenanceRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FinishMaintenanceHandler implements RequestHandler<FinishMaintenanceRequest, Void> {

    private final MaintenanceRepository maintenanceRepository;

    @Override
    public Void handle(FinishMaintenanceRequest request) {
        // TODO: Implement finish maintenance logic using maintenanceRepository
        return null;
    }

    @Override
    public Class<FinishMaintenanceRequest> getRequestType() {
        return FinishMaintenanceRequest.class;
    }
}
