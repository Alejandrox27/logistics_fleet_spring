package org.didiermej.logistic_fleet.vehicles.application.command.registerMaintenance;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.vehicles.domain.port.MaintenanceRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegisterMaintenanceHandler implements RequestHandler<RegisterMaintenanceRequest, Void> {

    private final MaintenanceRepository maintenanceRepository;

    @Override
    public Void handle(RegisterMaintenanceRequest request) {
        maintenanceRepository.registerMaintenance(request.getVehicleId(), request.getCost(), request.getDescription());
        return null;
    }

    @Override
    public Class<RegisterMaintenanceRequest> getRequestType() {
        return RegisterMaintenanceRequest.class;
    }
}
