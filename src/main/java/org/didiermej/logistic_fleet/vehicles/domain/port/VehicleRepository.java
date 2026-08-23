package org.didiermej.logistic_fleet.vehicles.domain.port;

import org.didiermej.logistic_fleet.vehicles.domain.entity.Vehicle;
import org.didiermej.logistic_fleet.vehicles.domain.enums.VehicleStatus;

import java.util.List;
import java.util.Optional;

public interface VehicleRepository {
    Vehicle save(Vehicle vehicle);
    Optional<Vehicle> findById(Integer id);
    List<Vehicle> findAll(String brand, String numberPlate, Short model, VehicleStatus status, int page, int size, String sortBy);
    void deleteById(Integer id);
    Optional<Vehicle> findByNumberPlate(String numberPlate);
    Vehicle changeStatus (Integer vehicleId, VehicleStatus status);
}