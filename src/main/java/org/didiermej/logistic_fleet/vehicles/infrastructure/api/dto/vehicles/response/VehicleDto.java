package org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.vehicles.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.vehicles.domain.enums.FuelType;
import org.didiermej.logistic_fleet.vehicles.domain.enums.VehicleStatus;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VehicleDto {
    private Integer idVehicle;
    private String numberPlate;
    private String brand;
    private Short model;
    private Integer loadCapacity;
    private Integer mileage;
    private Integer axles;
    private FuelType fuelType;
    private VehicleStatus status;
}
