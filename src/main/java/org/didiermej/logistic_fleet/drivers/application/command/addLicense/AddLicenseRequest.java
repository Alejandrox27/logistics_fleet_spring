package org.didiermej.logistic_fleet.drivers.application.command.addLicense;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AddLicenseRequest implements Request<AddLicenseResponse> {
    private Integer driverId;
    private Integer categoryId;
    private String description;
    private LocalDate issueDate;
    private LocalDate expiryDate;
}
