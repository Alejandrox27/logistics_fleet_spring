package org.didiermej.logistic_fleet.drivers.application.command.addLicense;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;
import org.didiermej.logistic_fleet.drivers.domain.entity.DriverLicense;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AddLicenseRequest implements Request<AddLicenseResponse> {
    private DriverLicense driverLicense;
}
