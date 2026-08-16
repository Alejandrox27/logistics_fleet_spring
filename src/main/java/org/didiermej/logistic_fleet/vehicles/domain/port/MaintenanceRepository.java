package org.didiermej.logistic_fleet.vehicles.domain.port;

import org.didiermej.logistic_fleet.vehicles.domain.entity.Maintenance;

import java.util.List;

public interface MaintenanceRepository {
    Maintenance save(Maintenance maintenance);
    List<Maintenance> findByVehicleId(Integer vehicleId);
    void registerMaintenance (Integer idVehicle, Double cost, String description);
    void finishMaintenance (Integer idVehicle);
}
