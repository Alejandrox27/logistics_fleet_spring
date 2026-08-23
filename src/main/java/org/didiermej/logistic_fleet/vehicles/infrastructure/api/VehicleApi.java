package org.didiermej.logistic_fleet.vehicles.infrastructure.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.didiermej.logistic_fleet.vehicles.domain.enums.VehicleStatus;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.vehicles.request.CreateVehicleDto;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.vehicles.request.UpdateVehicleDto;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.vehicles.response.VehicleDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Vehicles", description = "Operations related to fleet vehicle management and status changes")
@RequestMapping("/api/v2/vehicles")
public interface VehicleApi {

    @Operation(summary = "Get all vehicles", description = "Retrieves a cached list of all fleet vehicles.")
    @ApiResponse(responseCode = "200", description = "List of vehicles retrieved successfully")
    @GetMapping
    ResponseEntity<List<VehicleDto>> getAllVehicles(
            @Parameter(description = "Brand for the vehicle", example = "Nissan")
            @RequestParam(required = false) String brand,

            @Parameter(description = "Number plate of the vehicle", example = "VXZ123")
            @RequestParam(required = false) String numberPlate,

            @Parameter(description = "Year of fabrication of the vehicle", example = "2016")
            @RequestParam(required = false) Short model,

            @Parameter(description = "Actual status of the vehicle", example = "AVAILABLE")
            @RequestParam(required = false) VehicleStatus status,

            @Parameter(description = "Page number (0-based)", example = "0")
            @RequestParam(defaultValue = "0") int page,

            @Parameter(description = "Number of results per page", example = "10")
            @RequestParam(defaultValue = "10") int size,

            @Parameter(description = "Field name to sort by", example = "brand")
            @RequestParam(defaultValue = "brand") String sortBy
    );

    @Operation(summary = "Get vehicle by ID", description = "Retrieves the details of a specific vehicle by its unique ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Vehicle found and returned"),
            @ApiResponse(responseCode = "404", description = "Vehicle not found")
    })
    @GetMapping("/{id}")
    ResponseEntity<VehicleDto> getVehicleById(
            @Parameter(description = "ID of the vehicle to retrieve", example = "1")
            @PathVariable Integer id
    );

    @Operation(summary = "Get vehicle by plate number", description = "Retrieves vehicle details searching by Colombian license plate (e.g. ABC123).")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Vehicle found and returned"),
            @ApiResponse(responseCode = "404", description = "Vehicle with given plate not found")
    })
    @GetMapping("/number-plate")
    ResponseEntity<VehicleDto> getVehicleByNumberPlate(
            @Parameter(description = "License plate number", example = "KGT101")
            @RequestParam String numberPlate
    );

    @Operation(summary = "Create a new vehicle", description = "Registers a new fleet vehicle. Status defaults to AVAILABLE.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Vehicle created successfully"),
            @ApiResponse(responseCode = "400", description = "Validation error on vehicle data"),
            @ApiResponse(responseCode = "409", description = "Vehicle with this plate already exists")
    })
    @PostMapping
    ResponseEntity<VehicleDto> saveVehicle(@RequestBody @Valid CreateVehicleDto createVehicleDto);

    @Operation(summary = "Update an existing vehicle", description = "Updates details of an existing vehicle.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Vehicle updated successfully"),
            @ApiResponse(responseCode = "400", description = "Validation error on vehicle data"),
            @ApiResponse(responseCode = "404", description = "Vehicle not found")
    })
    @PutMapping
    ResponseEntity<VehicleDto> updateVehicle(@RequestBody @Valid UpdateVehicleDto updateVehicleDto);

    @Operation(summary = "Change vehicle status", description = "Modifies the operational status of a vehicle (AVAILABLE, IN_ROUTE, MAINTENANCE, INACTIVE).")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Vehicle status changed successfully"),
            @ApiResponse(responseCode = "404", description = "Vehicle not found")
    })
    @PatchMapping("/{id}/status")
    ResponseEntity<VehicleDto> changeStatusVehicle(
            @Parameter(description = "ID of the vehicle", example = "1")
            @PathVariable Integer id,
            @Parameter(description = "New vehicle status", example = "AVAILABLE")
            @RequestParam VehicleStatus status
    );

    @Operation(summary = "Delete a vehicle", description = "Asynchronously removes a vehicle from the system by ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "202", description = "Delete request accepted for processing"),
            @ApiResponse(responseCode = "404", description = "Vehicle not found")
    })
    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteVehicleById(
            @Parameter(description = "ID of the vehicle to delete", example = "1")
            @PathVariable Integer id
    );
}
