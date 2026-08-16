package org.didiermej.logistic_fleet.vehicles.domain.port;

import org.didiermej.logistic_fleet.vehicles.domain.entity.Maintenance;
import org.didiermej.logistic_fleet.vehicles.domain.entity.MonthlyMaintenanceCost;

import java.util.List;
import java.util.Optional;

public interface MaintenanceRepository {
    List<Maintenance> findByVehicleId(Integer vehicleId);
    Optional<Maintenance> findById (Integer maintenanceId);
    void registerMaintenance (Integer idVehicle, Double cost, String description);
    void finishMaintenance (Integer idVehicle);
    void deleteMaintenanceById (Integer idMaintenance);
    List<MonthlyMaintenanceCost> getMonthlyMaintenanceCost();
}
