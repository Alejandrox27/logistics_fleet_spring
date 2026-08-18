package org.didiermej.logistic_fleet.routes.application.query.getAll;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.routes.domain.entity.Route;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetAllRoutesResponse {
    private List<Route> routes;
}
