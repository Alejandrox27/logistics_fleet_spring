package org.didiermej.logistic_fleet.vehicles.domain.exception;

public class VehicleNotFoundException extends RuntimeException {
    public VehicleNotFoundException(Integer vehicleId) {
        super("The vehicle with id "+ vehicleId + " doesn't exists");
    }
}
