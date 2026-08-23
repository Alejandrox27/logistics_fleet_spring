package org.didiermej.logistic_fleet.routes.application.query.getAll;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.routes.domain.entity.Route;
import org.didiermej.logistic_fleet.routes.domain.port.RouteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetAllRoutesHandler implements RequestHandler<GetAllRoutesRequest, GetAllRoutesResponse> {

    private final RouteRepository routeRepository;

    @Override
    public GetAllRoutesResponse handle(GetAllRoutesRequest request) {
        List<Route> routes = routeRepository.findAll(
                request.getOrigin(),
                request.getDestination(),
                request.getTravelDate(),
                request.getStatus(),
                request.getStartDate(),
                request.getEndDate(),
                request.getPage(),
                request.getSize(),
                request.getSortBy()
        );

        return GetAllRoutesResponse.builder()
                .routes(routes)
                .build();
    }

    @Override
    public Class<GetAllRoutesRequest> getRequestType() {
        return GetAllRoutesRequest.class;
    }
}
