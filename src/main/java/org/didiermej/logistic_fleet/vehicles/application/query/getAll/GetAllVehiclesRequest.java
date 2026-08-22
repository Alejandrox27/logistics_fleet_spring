package org.didiermej.logistic_fleet.vehicles.application.query.getAll;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetAllVehiclesRequest implements Request<GetAllVehiclesResponse> {
    private int page;
    private int size;
    private String sortBy;
}
