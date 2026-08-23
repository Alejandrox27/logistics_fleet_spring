package org.didiermej.logistic_fleet.routes.infrastructure.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.didiermej.logistic_fleet.routes.domain.enums.RouteStatus;
import org.didiermej.logistic_fleet.routes.infrastructure.api.dto.request.CompleteRouteDto;
import org.didiermej.logistic_fleet.routes.infrastructure.api.dto.request.CreateRouteDto;
import org.didiermej.logistic_fleet.routes.infrastructure.api.dto.request.UpdateRouteDto;
import org.didiermej.logistic_fleet.routes.infrastructure.api.dto.response.RouteDto;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Tag(name = "Routes", description = "Operations for route planning, creation, updates, and completion")
@RequestMapping("/api/v2/routes")
public interface RouteApi {

    @Operation(summary = "Get all routes", description = "Retrieves a cached list of all routes with nested driver and vehicle details.")
    @ApiResponse(responseCode = "200", description = "List of routes retrieved successfully")
    @GetMapping
    ResponseEntity<List<RouteDto>> getAllRoutes(
            @Parameter(description = "Origin of the route", example = "Bogota")
            @RequestParam(required = false) String origin,

            @Parameter(description = "Destination of the route", example = "Cartagena")
            @RequestParam(required = false) String destination,

            @Parameter(description = "Filter by exact travel date (YYYY-MM-DD)", example = "2026-08-23")
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate travelDate,

            @Parameter(description = "Status of the route", example = "IN_PROGRESS")
            @RequestParam(required = false) RouteStatus status,

            @Parameter(description = "Start travel date (YYYY-MM-DD)", example = "2026-01-01")
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,

            @Parameter(description = "End travel date (YYYY-MM-DD)", example = "2026-12-31")
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,

            @Parameter(description = "Page number (0-based)", example = "0")
            @RequestParam(defaultValue = "0") int page,

            @Parameter(description = "Number of results per page", example = "10")
            @RequestParam(defaultValue = "10") int size,

            @Parameter(description = "Field name to sort by", example = "travelDate")
            @RequestParam(defaultValue = "travelDate") String sortBy
    );

    @Operation(summary = "Get route by ID", description = "Retrieves specific route details including driver and vehicle info by route ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Route found and returned"),
            @ApiResponse(responseCode = "404", description = "Route not found")
    })
    @GetMapping("/{id}")
    ResponseEntity<RouteDto> getRouteById(
            @Parameter(description = "ID of the route to retrieve", example = "1")
            @PathVariable("id") Integer id
    );

    @Operation(summary = "Create/Start a route", description = "Creates a new route using stored procedure. Sets route to IN_PROGRESS and updates driver and vehicle status to IN_ROUTE.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Route started successfully"),
            @ApiResponse(responseCode = "400", description = "Validation error on route data"),
            @ApiResponse(responseCode = "404", description = "Driver or Vehicle not found or not available")
    })
    @PostMapping
    ResponseEntity<Void> createRoute(@RequestBody @Valid CreateRouteDto createRouteDto);

    @Operation(summary = "Update route details", description = "Updates general route data manually.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Route updated successfully"),
            @ApiResponse(responseCode = "400", description = "Validation error on route data"),
            @ApiResponse(responseCode = "404", description = "Route, Driver, or Vehicle not found")
    })
    @PutMapping
    ResponseEntity<RouteDto> updateRoute(@RequestBody @Valid UpdateRouteDto updateRouteDto);

    @Operation(summary = "Complete a route", description = "Finishes a route via stored procedure. Sets status to COMPLETED, records distance and fuel consumed, increases vehicle mileage, and frees driver and vehicle to AVAILABLE.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Route completed successfully"),
            @ApiResponse(responseCode = "400", description = "Validation error on completion data"),
            @ApiResponse(responseCode = "404", description = "Route not found")
    })
    @PatchMapping("/finish")
    ResponseEntity<Void> completeRoute(@RequestBody @Valid CompleteRouteDto completeRouteDto);

    @Operation(summary = "Delete a route", description = "Asynchronously deletes a route record by its ID.")
    @ApiResponses({
            @ApiResponse(responseCode = "202", description = "Delete request accepted for processing"),
            @ApiResponse(responseCode = "404", description = "Route not found")
    })
    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteRoute(
            @Parameter(description = "ID of the route to delete", example = "1")
            @PathVariable("id") Integer id
    );
}
