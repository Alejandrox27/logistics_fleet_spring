package org.didiermej.logistic_fleet.vehicles.application.command.finishMaintenance;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class FinishMaintenanceRequest implements Request<Void> {
    private Integer vehicleId;
}
