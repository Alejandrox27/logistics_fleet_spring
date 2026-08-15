package org.didiermej.logistic_fleet.drivers.application.query.getAll;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;

@Data
@NoArgsConstructor
public class GetAllDriversRequest implements Request<GetAllDriversResponse> {
}
