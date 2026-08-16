package org.didiermej.logistic_fleet.vehicles.application.query.getMaintenancesFromVehicle;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetMaintenancesRequest implements Request<GetMaintenancesResponse> {
    private Integer vehicleId;
}
