package org.didiermej.logistic_fleet.vehicles.application.query.getMonthlyCosts;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.vehicles.domain.entity.MonthlyMaintenanceCost;
import org.didiermej.logistic_fleet.vehicles.domain.port.MaintenanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetMonthlyCostsHandler implements RequestHandler<GetMonthlyCostsRequest, GetMonthlyCostsResponse> {

    private final MaintenanceRepository maintenanceRepository;

    @Override
    public GetMonthlyCostsResponse handle(GetMonthlyCostsRequest request) {
        List<MonthlyMaintenanceCost> monthlyMaintenanceCostList = maintenanceRepository.getMonthlyMaintenanceCost();
        
        return GetMonthlyCostsResponse.builder()
                .monthlyCosts(monthlyMaintenanceCostList)
                .build();
    }

    @Override
    public Class<GetMonthlyCostsRequest> getRequestType() {
        return GetMonthlyCostsRequest.class;
    }
}
