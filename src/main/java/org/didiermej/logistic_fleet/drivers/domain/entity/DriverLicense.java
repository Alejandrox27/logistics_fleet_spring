package org.didiermej.logistic_fleet.drivers.domain.entity;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class DriverLicense {
    private Integer idLicense;
    private LocalDate issueDate;
    private LocalDate expiryDate;
    private String description;
    private Integer idCategory;
    private Integer idDriver;

    public boolean isExpired () {
        return expiryDate != null && expiryDate.isBefore(LocalDate.now());
    }
}
