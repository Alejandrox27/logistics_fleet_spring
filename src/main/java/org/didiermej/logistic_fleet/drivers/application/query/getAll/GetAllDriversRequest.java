package org.didiermej.logistic_fleet.drivers.application.query.getAll;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetAllDriversRequest implements Request<GetAllDriversResponse> {
}
