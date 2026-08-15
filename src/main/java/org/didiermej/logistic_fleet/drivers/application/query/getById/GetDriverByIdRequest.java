package org.didiermej.logistic_fleet.drivers.application.query.getById;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetDriverByIdRequest implements Request<GetDriverByIdResponse> {
    private Integer driverId;
}
