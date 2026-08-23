package org.didiermej.logistic_fleet.drivers.application.query.getAll;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;
import org.didiermej.logistic_fleet.drivers.domain.enums.DriverStatus;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetAllDriversRequest implements Request<GetAllDriversResponse> {
    private String name;
    private String lastName;
    private DriverStatus status;
    private int page;
    private int size;
    private String sortBy;
}
