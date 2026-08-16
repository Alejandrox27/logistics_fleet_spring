package org.didiermej.logistic_fleet.vehicles.application.query.getMonthlyCosts;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.vehicles.domain.port.MaintenanceRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetMonthlyCostsHandler implements RequestHandler<GetMonthlyCostsRequest, GetMonthlyCostsResponse> {

    private final MaintenanceRepository maintenanceRepository;

    @Override
    public GetMonthlyCostsResponse handle(GetMonthlyCostsRequest request) {
        // TODO: Implement get monthly costs logic using maintenanceRepository
        return null;
    }

    @Override
    public Class<GetMonthlyCostsRequest> getRequestType() {
        return GetMonthlyCostsRequest.class;
    }
}
