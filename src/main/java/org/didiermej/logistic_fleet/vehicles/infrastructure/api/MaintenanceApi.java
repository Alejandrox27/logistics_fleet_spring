package org.didiermej.logistic_fleet.vehicles.infrastructure.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.maintenances.request.RegisterMaintenanceDto;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.maintenances.response.MaintenanceDto;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.maintenances.response.MonthlyMaintenanceCostDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Maintenances", description = "Operations for vehicle maintenance tracking and monthly cost analytics")
@RequestMapping("/api/v2/maintenances")
public interface MaintenanceApi {

    @Operation(summary = "Get monthly maintenance costs", description = "Retrieves aggregated maintenance costs per month and year.")
    @ApiResponse(responseCode = "200", description = "Monthly maintenance costs retrieved successfully")
    @GetMapping
    ResponseEntity<List<MonthlyMaintenanceCostDto>> getMonthlyMaintenanceCost();

    @Operation(summary = "Get maintenances by vehicle ID", description = "Retrieves the full maintenance history for a specific vehicle.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "List of maintenances retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Vehicle not found")
    })
    @GetMapping("/vehicle/{vehicleId}")
    ResponseEntity<List<MaintenanceDto>> getMaintenancesByVehicleId(
            @Parameter(description = "ID of the vehicle", example = "1")
            @PathVariable Integer vehicleId
    );

    @Operation(summary = "Register vehicle maintenance", description = "Initiates maintenance for a vehicle using stored procedure and sets vehicle status to MAINTENANCE.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Maintenance registered successfully"),
            @ApiResponse(responseCode = "400", description = "Validation error on maintenance data"),
            @ApiResponse(responseCode = "404", description = "Vehicle not found")
    })
    @PostMapping
    ResponseEntity<Void> registerMaintenance(@RequestBody @Valid RegisterMaintenanceDto registerMaintenanceDto);

    @Operation(summary = "Finish vehicle maintenance", description = "Completes ongoing maintenance for a vehicle using stored procedure and restores status to AVAILABLE.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Maintenance finished successfully"),
            @ApiResponse(responseCode = "404", description = "Vehicle not found")
    })
    @PatchMapping("/finish/{vehicleId}")
    ResponseEntity<Void> finishMaintenance(
            @Parameter(description = "ID of the vehicle finishing maintenance", example = "1")
            @PathVariable Integer vehicleId
    );

    @Operation(summary = "Delete maintenance record", description = "Removes a specific maintenance log entry by its ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Maintenance record deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Maintenance record not found")
    })
    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteMaintenanceById(
            @Parameter(description = "ID of the maintenance record to delete", example = "1")
            @PathVariable Integer id
    );
}