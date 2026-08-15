package org.didiermej.logistic_fleet.drivers.domain.port;

import org.didiermej.logistic_fleet.drivers.domain.entity.DriverLicense;

import java.util.List;

public interface DriverLicenseRepository {
    DriverLicense save(DriverLicense driverLicense);
    List<DriverLicense> findByDriverId(Integer driverId);
}
