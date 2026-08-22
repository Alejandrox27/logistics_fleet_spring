package org.didiermej.logistic_fleet.routes.application.query.getAll;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetAllRoutesRequest implements Request<GetAllRoutesResponse> {
    private int page;
    private int size;
    private String sortBy;
}
