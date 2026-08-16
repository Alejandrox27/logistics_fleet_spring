package org.didiermej.logistic_fleet.vehicles.application.command.changeStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;
import org.didiermej.logistic_fleet.vehicles.domain.enums.VehicleStatus;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChangeStatusVehicleRequest implements Request<ChangeStatusVehicleResponse> {
    private Integer vehicleId;
    private VehicleStatus vehicleStatus;
}
