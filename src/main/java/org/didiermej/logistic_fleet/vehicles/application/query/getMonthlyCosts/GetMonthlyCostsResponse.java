package org.didiermej.logistic_fleet.vehicles.application.query.getMonthlyCosts;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.vehicles.domain.entity.MonthlyMaintenanceCost;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetMonthlyCostsResponse {
    private List<MonthlyMaintenanceCost> monthlyCosts;
}
