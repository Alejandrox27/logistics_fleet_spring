package org.didiermej.logistic_fleet.vehicles.application.query.getById;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetVehicleByIdRequest implements Request<GetVehicleByIdResponse> {
    private Integer vehicleId;
}
