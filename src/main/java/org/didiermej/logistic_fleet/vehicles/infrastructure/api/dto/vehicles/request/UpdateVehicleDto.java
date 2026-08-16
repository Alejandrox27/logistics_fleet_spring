package org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.vehicles.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.vehicles.domain.enums.FuelType;
import org.didiermej.logistic_fleet.vehicles.domain.enums.VehicleStatus;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateVehicleDto {
    @NotNull(message = "Must have an id to process")
    @Positive(message = "The id of the vehicle must be positive")
    private Integer idVehicle;

    @NotBlank(message = "Number plate is required")
    @Pattern(
            regexp = "^[A-Z]{3}[0-9]{3}$",
            message = "Number plate must be in valid format (e.g. ABC123)"
    )
    private String numberPlate;

    @NotBlank(message = "Brand is required")
    @Size(max = 50, message = "Brand cannot exceed 50 characters")
    private String brand;

    @NotNull(message = "Model year is required")
    @Min(value = 1900, message = "Model year must be greater than 1900")
    private Short model;

    @Positive(message = "Load capacity must be positive")
    private Integer loadCapacity;

    @NotNull(message = "Mileage is required")
    @PositiveOrZero(message = "Mileage cannot be negative")
    private Integer mileage;

    @Positive(message = "Axles must be positive")
    private Integer axles;

    @NotNull(message = "Fuel type is required")
    private FuelType fuelType;

    private VehicleStatus status;
}
