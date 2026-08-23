package org.didiermej.logistic_fleet.routes.application.query.getAll;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;
import org.didiermej.logistic_fleet.routes.domain.enums.RouteStatus;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetAllRoutesRequest implements Request<GetAllRoutesResponse> {
    private String origin;
    private String destination;
    private LocalDate travelDate;
    private RouteStatus status;
    private LocalDate startDate;
    private LocalDate endDate;
    private int page;
    private int size;
    private String sortBy;
}
