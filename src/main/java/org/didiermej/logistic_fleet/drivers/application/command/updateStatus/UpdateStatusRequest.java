package org.didiermej.logistic_fleet.drivers.application.command.updateStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;
import org.didiermej.logistic_fleet.drivers.domain.enums.DriverStatus;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateStatusRequest implements Request<UpdateStatusResponse> {
    private Integer driverId;
    private DriverStatus driverStatus;
}
