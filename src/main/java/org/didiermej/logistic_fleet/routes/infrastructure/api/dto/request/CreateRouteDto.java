package org.didiermej.logistic_fleet.routes.infrastructure.api.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateRouteDto {

    @NotBlank(message = "Origin is required")
    @Size(max = 50, message = "Origin cannot exceed 50 characters")
    private String origin;

    @NotBlank(message = "Destination is required")
    @Size(max = 50, message = "Destination cannot exceed 50 characters")
    private String destination;

    @NotNull(message = "Vehicle ID is required")
    @Positive(message = "Vehicle ID must be positive")
    private Integer idVehicle;

    @NotNull(message = "Driver ID is required")
    @Positive(message = "Driver ID must be positive")
    private Integer idDriver;

    @NotNull(message = "Travel date is required")
    private LocalDate travelDate;

    @NotNull(message = "Distance is required")
    @Positive(message = "Distance must be positive")
    private Double distance;
}
