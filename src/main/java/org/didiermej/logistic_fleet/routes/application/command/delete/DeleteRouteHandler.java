package org.didiermej.logistic_fleet.routes.application.command.delete;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.routes.domain.port.RouteRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteRouteHandler implements RequestHandler<DeleteRouteRequest, Void> {

    private final RouteRepository routeRepository;

    @Override
    public Void handle(DeleteRouteRequest request) {
        routeRepository.deleteById(request.getIdRoute());
        return null;
    }

    @Override
    public Class<DeleteRouteRequest> getRequestType() {
        return DeleteRouteRequest.class;
    }
}
