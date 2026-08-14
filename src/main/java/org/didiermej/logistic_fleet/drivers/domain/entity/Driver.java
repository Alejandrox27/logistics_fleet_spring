package org.didiermej.logistic_fleet.drivers.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.drivers.domain.enums.DriverStatus;

import java.time.LocalDate;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Driver {
    private Integer idDriver;
    private Integer numIdentification;
    private String name;
    private String lastName;
    private String secondLastName;
    private LocalDate contratationDate;
    private DriverStatus driverStatus;
    private List<DriverLicense> licenseList;

    public boolean hasExpiredLicense() {
        if (licenseList == null || licenseList.isEmpty()) return true;
        return licenseList.stream().anyMatch(DriverLicense::isExpired);
    }

}
