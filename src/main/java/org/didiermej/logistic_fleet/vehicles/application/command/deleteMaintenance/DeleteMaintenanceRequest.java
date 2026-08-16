package org.didiermej.logistic_fleet.vehicles.application.command.deleteMaintenance;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DeleteMaintenanceRequest implements Request<Void> {
    private Integer id;
}
