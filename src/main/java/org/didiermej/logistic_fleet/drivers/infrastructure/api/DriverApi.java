package org.didiermej.logistic_fleet.drivers.infrastructure.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.didiermej.logistic_fleet.drivers.domain.enums.DriverStatus;
import org.didiermej.logistic_fleet.drivers.infrastructure.api.dto.request.AddLicenseDto;
import org.didiermej.logistic_fleet.drivers.infrastructure.api.dto.request.CreateDriverDto;
import org.didiermej.logistic_fleet.drivers.infrastructure.api.dto.request.UpdateDriverDto;
import org.didiermej.logistic_fleet.drivers.infrastructure.api.dto.response.DriverDto;
import org.didiermej.logistic_fleet.drivers.infrastructure.api.dto.response.DriverLicenseDto;
import org.didiermej.logistic_fleet.drivers.infrastructure.api.dto.response.LicenseCategoryDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Drivers", description = "Operations related to driver management, status, and licenses")
@RequestMapping("/api/v2/drivers")
public interface DriverApi {

    @Operation(summary = "Get all drivers", description = "Retrieves a paginated and sorted list of drivers.")
    @ApiResponse(responseCode = "200", description = "List of drivers retrieved successfully")
    @GetMapping
    ResponseEntity<List<DriverDto>> getAllDrivers(
            @Parameter(description = "filter by name (default null)" , example = "Juan")
            @RequestParam(required = false) String name,

            @Parameter(description = "filter by lastname (default null)" , example = "Martinez")
            @RequestParam(required = false) String lastName,

            @Parameter(description = "filter by status (default null)" , example = "AVAILABLE")
            @RequestParam(required = false) DriverStatus status,

            @Parameter(description = "Page number (0-based)", example = "0")
            @RequestParam(defaultValue = "0") int page,

            @Parameter(description = "Number of results per page", example = "10")
            @RequestParam(defaultValue = "10") int size,

            @Parameter(description = "Field name to sort by", example = "lastName")
            @RequestParam(defaultValue = "lastName") String sortBy
    );

    @Operation(summary = "Get all license categories", description = "Retrieves all available driver license categories.")
    @ApiResponse(responseCode = "200", description = "List of license categories retrieved successfully")
    @GetMapping("/categories")
    ResponseEntity<List<LicenseCategoryDto>> getAllLicenseCategories();

    @Operation(summary = "Get driver by ID", description = "Retrieves the details of a specific driver by their unique ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Driver found and returned"),
            @ApiResponse(responseCode = "404", description = "Driver not found")
    })
    @GetMapping("/{id}")
    ResponseEntity<DriverDto> getDriverById(
            @Parameter(description = "ID of the driver to retrieve", example = "1")
            @PathVariable Integer id
    );

    @Operation(summary = "Get licenses for a driver", description = "Retrieves all driver licenses associated with a specific driver ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "List of driver licenses retrieved"),
            @ApiResponse(responseCode = "404", description = "Driver not found")
    })
    @GetMapping("/{id}/licenses")
    ResponseEntity<List<DriverLicenseDto>> getDriverLicenses(
            @Parameter(description = "ID of the driver whose licenses to retrieve", example = "1")
            @PathVariable Integer id
    );

    @Operation(summary = "Create a new driver", description = "Registers a new driver in the system. Status defaults to AVAILABLE.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Driver created successfully"),
            @ApiResponse(responseCode = "400", description = "Validation error on request body"),
            @ApiResponse(responseCode = "409", description = "Driver identification number already exists")
    })
    @PostMapping
    ResponseEntity<DriverDto> saveDriver(@RequestBody @Valid CreateDriverDto createDriverDto);

    @Operation(summary = "Update an existing driver", description = "Updates driver personal details and status.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Driver updated successfully"),
            @ApiResponse(responseCode = "400", description = "Validation error on request body"),
            @ApiResponse(responseCode = "404", description = "Driver not found")
    })
    @PutMapping
    ResponseEntity<DriverDto> updateDriver(@RequestBody @Valid UpdateDriverDto updateDriverDto);

    @Operation(summary = "Delete a driver", description = "Asynchronously removes a driver from the system by their ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "202", description = "Delete request accepted for processing"),
            @ApiResponse(responseCode = "404", description = "Driver not found")
    })
    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteDriverById(
            @Parameter(description = "ID of the driver to delete", example = "1")
            @PathVariable Integer id
    );

    @Operation(summary = "Add license to a driver", description = "Assigns a new license category to an existing driver.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "License assigned successfully"),
            @ApiResponse(responseCode = "400", description = "Validation error on request body"),
            @ApiResponse(responseCode = "404", description = "Driver or License Category not found")
    })
    @PatchMapping("/add-license")
    ResponseEntity<DriverLicenseDto> addLicenseToDriver(@RequestBody @Valid AddLicenseDto addLicenseDto);

    @Operation(summary = "Update driver status", description = "Directly modifies the operational status of a driver (AVAILABLE, IN_ROUTE, INACTIVE).")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Driver status updated successfully"),
            @ApiResponse(responseCode = "404", description = "Driver not found")
    })
    @PatchMapping("/{id}/status")
    ResponseEntity<DriverDto> updateStatusDriver(
            @Parameter(description = "ID of the driver", example = "1")
            @PathVariable Integer id,
            @Parameter(description = "New operational status", example = "AVAILABLE")
            @RequestParam DriverStatus driverStatus
    );
}
