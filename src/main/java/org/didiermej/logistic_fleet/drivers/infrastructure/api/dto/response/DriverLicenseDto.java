package org.didiermej.logistic_fleet.drivers.infrastructure.api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DriverLicenseDto {
    private Integer idLicense;
    private DriverDto driver;
    private LicenseCategoryDto category;
    private String description;
    private LocalDate issueDate;
    private LocalDate expiryDate;

}
