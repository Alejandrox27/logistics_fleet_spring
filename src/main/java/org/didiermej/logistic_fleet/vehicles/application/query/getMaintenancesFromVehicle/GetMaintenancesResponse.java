package org.didiermej.logistic_fleet.vehicles.application.query.getMaintenancesFromVehicle;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.vehicles.domain.entity.Maintenance;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetMaintenancesResponse {
    private List<Maintenance> maintenances;
}
