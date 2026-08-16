package org.didiermej.logistic_fleet.vehicles.application.command.registerMaintenance;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterMaintenanceRequest implements Request<Void> {
    private Integer vehicleId;
    private Double cost;
    private String description;
}
