package org.didiermej.logistic_fleet.vehicles.application.query.getAll;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;

@Data
@NoArgsConstructor
public class GetAllVehiclesRequest implements Request<GetAllVehiclesResponse> {
}
