package org.didiermej.logistic_fleet.drivers.infrastructure.api;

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

@RequestMapping("/v2/drivers")
public interface DriverApi {
    @GetMapping
    ResponseEntity<List<DriverDto>> getAllDrivers();

    @GetMapping("/categories")
    ResponseEntity<List<LicenseCategoryDto>> getAllLicenseCategories();

    @GetMapping("/{id}")
    ResponseEntity<DriverDto> getDriverById(@PathVariable Integer id);

    @GetMapping("/{id}/licenses")
    ResponseEntity<List<DriverLicenseDto>> getDriverLicenses(@PathVariable Integer id);
    
    @PostMapping
    ResponseEntity<DriverDto> saveDriver(@RequestBody @Valid CreateDriverDto createDriverDto);

    @PutMapping
    ResponseEntity<DriverDto> updateDriver(@RequestBody @Valid UpdateDriverDto updateDriverDto);

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteDriverById(@PathVariable Integer id);

    @PatchMapping("/add-license")
    ResponseEntity<DriverLicenseDto> addLicenseToDriver(@RequestBody @Valid AddLicenseDto addLicenseDto);

    @PatchMapping("/{id}/status")
    ResponseEntity<DriverDto> updateStatusDriver(@PathVariable Integer id, @RequestParam DriverStatus driverStatus);
}
