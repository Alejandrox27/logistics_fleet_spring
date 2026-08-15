package org.didiermej.logistic_fleet.drivers.application.command.update;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;
import org.didiermej.logistic_fleet.drivers.domain.enums.DriverStatus;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateDriverRequest implements Request<UpdateDriverResponse> {
    private Integer driverId;
    private Integer numIdentification;
    private String name;
    private String lastName;
    private String secondLastName;
    private LocalDate contratationDate;
    private DriverStatus driverStatus;
}
