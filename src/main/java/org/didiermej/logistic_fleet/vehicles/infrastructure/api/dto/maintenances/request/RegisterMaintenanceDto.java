package org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.maintenances.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterMaintenanceDto {
    @NotNull(message = "The request must have a vehicle id")
    @Positive(message = "The request id must be positive")
    private Integer vehicleId;

    @NotNull(message = "The cost of the maintenance must not be null")
    @Min(value = 30, message = "The cost of the maintenance must be greater than $30")
    private Double cost;

    @Size(max = 50, message = "Description cannot exceed 50 characters")
    private String description;
}
