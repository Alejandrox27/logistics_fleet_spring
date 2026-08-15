package org.didiermej.logistic_fleet.drivers.infrastructure.api.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.drivers.domain.enums.DriverStatus;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateDriverDto {
    @NotNull(message = "Add a driver id to update")
    @Positive(message = "The id driver must be positive")
    private Integer driverId;

    @NotNull(message = "Identification number is required")
    @Positive(message = "Identification number must be positive")
    private Integer numIdentification;

    @NotBlank(message = "Name is required")
    @Size(min = 1, max = 50, message = "Name must be between 1 and 50 characters")
    private String name;

    @NotBlank(message = "Last name is required")
    @Size(min = 1, max = 50, message = "Last name must be between 1 and 50 characters")
    private String lastName;

    @Size(max = 50, message = "Second last name cannot exceed 50 characters")
    private String secondLastName;

    @NotNull(message = "Contratation date is required")
    @PastOrPresent(message = "Contratation date cannot be in the future")
    private LocalDate contratationDate;

    private DriverStatus driverStatus;
}
