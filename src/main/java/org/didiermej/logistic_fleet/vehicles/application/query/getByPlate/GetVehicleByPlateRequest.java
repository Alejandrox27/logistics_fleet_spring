package org.didiermej.logistic_fleet.vehicles.application.query.getByPlate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetVehicleByPlateRequest implements Request<GetVehicleByPlateResponse> {
    private String numberPlate;
}
