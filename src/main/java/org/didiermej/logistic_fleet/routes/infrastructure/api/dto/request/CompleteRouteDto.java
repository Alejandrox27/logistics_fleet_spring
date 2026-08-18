package org.didiermej.logistic_fleet.routes.infrastructure.api.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CompleteRouteDto {

    @NotNull(message = "Route ID is required")
    @Positive(message = "Route ID must be positive")
    private Integer idRoute;

    @NotNull(message = "Fuel consumed is required")
    @Positive(message = "Fuel consumed must be positive")
    private Double fuelConsumed;

    @NotNull(message = "Distance is required")
    @Positive(message = "Distance must be positive")
    private Double distance;
}
