package org.didiermej.logistic_fleet.drivers.domain.exception;

public class DriverNotFoundException extends RuntimeException {
    public DriverNotFoundException(Integer driverId) {
        super("The user with id "+ driverId + " doesn't exists");
    }
}
