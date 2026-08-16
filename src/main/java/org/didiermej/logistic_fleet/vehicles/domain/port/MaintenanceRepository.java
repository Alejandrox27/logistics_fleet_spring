package org.didiermej.logistic_fleet.vehicles.domain.port;

import org.didiermej.logistic_fleet.vehicles.domain.entity.Maintenance;
import org.didiermej.logistic_fleet.vehicles.domain.entity.MonthlyMaintenanceCost;

import java.util.List;

public interface MaintenanceRepository {
    List<Maintenance> findByVehicleId(Integer vehicleId);
    void registerMaintenance (Integer idVehicle, Double cost, String description);
    void finishMaintenance (Integer idVehicle);
    void deleteMaintenanceById (Integer idMaintenance);
    List<MonthlyMaintenanceCost> getMonthlyMaintenanceCost();
}
