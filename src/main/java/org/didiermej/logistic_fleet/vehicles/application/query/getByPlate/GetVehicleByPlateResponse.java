package org.didiermej.logistic_fleet.vehicles.application.query.getByPlate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.vehicles.domain.entity.Vehicle;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetVehicleByPlateResponse {
    private Vehicle vehicle;
}
