package org.didiermej.logistic_fleet.drivers.application.query.getLicensesFromDriver;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GetLicensesRequest implements Request<GetLicensesResponse> {
    private Integer driverId;
}
