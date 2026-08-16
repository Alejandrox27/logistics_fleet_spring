package org.didiermej.logistic_fleet.vehicles.application.command.deleteMaintenance;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.vehicles.domain.port.MaintenanceRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteMaintenanceHandler implements RequestHandler<DeleteMaintenanceRequest, Void> {
    private final MaintenanceRepository maintenanceRepository;

    @Override
    public Void handle(DeleteMaintenanceRequest request) {
        maintenanceRepository.deleteMaintenanceById(request.getId());

        return null;
    }

    @Override
    public Class<DeleteMaintenanceRequest> getRequestType() {
        return DeleteMaintenanceRequest.class;
    }
}
