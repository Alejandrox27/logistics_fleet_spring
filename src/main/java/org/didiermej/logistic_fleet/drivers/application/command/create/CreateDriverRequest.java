package org.didiermej.logistic_fleet.drivers.application.command.create;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;
import org.didiermej.logistic_fleet.drivers.domain.enums.DriverStatus;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateDriverRequest implements Request<CreateDriverResponse> {
    private Integer numIdentification;
    private String name;
    private String lastName;
    private String secondLastName;
    private LocalDate contratationDate;
    private DriverStatus driverStatus;
}
