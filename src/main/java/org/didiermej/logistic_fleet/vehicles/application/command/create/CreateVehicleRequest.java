package org.didiermej.logistic_fleet.vehicles.application.command.create;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;
import org.didiermej.logistic_fleet.vehicles.domain.enums.FuelType;
import org.didiermej.logistic_fleet.vehicles.domain.enums.VehicleStatus;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateVehicleRequest implements Request<CreateVehicleResponse> {
    private String numberPlate;
    private String brand;
    private Short model;
    private Integer loadCapacity;
    private Integer mileage;
    private Integer axles;
    private FuelType fuelType;
    private VehicleStatus status;
}
