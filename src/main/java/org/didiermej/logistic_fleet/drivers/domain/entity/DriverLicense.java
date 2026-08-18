package org.didiermej.logistic_fleet.drivers.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DriverLicense {
    private Integer idLicense;
    private LocalDate issueDate;
    private LocalDate expiryDate;
    private String description;
    private LicenseCategory category;
    private Driver driver;

    public boolean isExpired () {
        return expiryDate != null && expiryDate.isBefore(LocalDate.now());
    }
}
