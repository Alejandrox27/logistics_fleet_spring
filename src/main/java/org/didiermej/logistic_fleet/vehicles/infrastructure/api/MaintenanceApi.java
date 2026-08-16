package org.didiermej.logistic_fleet.vehicles.infrastructure.api;

import jakarta.validation.Valid;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.maintenances.request.RegisterMaintenanceDto;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.maintenances.response.MaintenanceDto;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.maintenances.response.MonthlyMaintenanceCostDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/v2/maintenances")
public interface MaintenanceApi {

    @GetMapping
    ResponseEntity<List<MonthlyMaintenanceCostDto>> getMonthlyMaintenanceCost();

    @GetMapping("/vehicle/{vehicleId}")
    ResponseEntity<List<MaintenanceDto>> getMaintenancesByVehicleId(@PathVariable Integer vehicleId);

    @PostMapping
    ResponseEntity<Void> registerMaintenance(@RequestBody @Valid RegisterMaintenanceDto registerMaintenanceDto);

    @PatchMapping("/finish/{vehicleId}")
    ResponseEntity<Void> finishMaintenance(@PathVariable Integer vehicleId);

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteMaintenanceById(@PathVariable Integer id);
}