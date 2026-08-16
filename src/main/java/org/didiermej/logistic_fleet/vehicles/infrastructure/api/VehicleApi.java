package org.didiermej.logistic_fleet.vehicles.infrastructure.api;

import jakarta.validation.Valid;
import org.didiermej.logistic_fleet.vehicles.domain.enums.VehicleStatus;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.vehicles.request.CreateVehicleDto;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.vehicles.request.UpdateVehicleDto;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.vehicles.response.VehicleDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/v2/vehicles")
public interface VehicleApi {
    @GetMapping
    ResponseEntity<List<VehicleDto>> getAllVehicles();

    @GetMapping("/{id}")
    ResponseEntity<VehicleDto> getVehicleById(@PathVariable Integer id);

    @GetMapping("/number-plate")
    ResponseEntity<VehicleDto> getVehicleByNumberPlate (@RequestParam String numberPlate);

    @PostMapping
    ResponseEntity<VehicleDto> saveVehicle(@RequestBody @Valid CreateVehicleDto createVehicleDto);

    @PutMapping
    ResponseEntity<VehicleDto> updateVehicle(@RequestBody @Valid UpdateVehicleDto updateVehicleDto);

    @PatchMapping("/{id}/status")
    ResponseEntity<VehicleDto> changeStatusVehicle (@PathVariable Integer id, @RequestParam VehicleStatus status);

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteVehicleById(@PathVariable Integer id);
}
