package org.didiermej.logistic_fleet.routes.infrastructure.api;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Mediator;
import org.didiermej.logistic_fleet.routes.infrastructure.api.dto.request.CompleteRouteDto;
import org.didiermej.logistic_fleet.routes.infrastructure.api.dto.request.CreateRouteDto;
import org.didiermej.logistic_fleet.routes.infrastructure.api.dto.request.UpdateRouteDto;
import org.didiermej.logistic_fleet.routes.infrastructure.api.dto.response.RouteDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class RouteController implements RouteApi{
    private final Mediator mediator;

    @Override
    public ResponseEntity<List<RouteDto>> getAllRoutes() {
        return null;
    }

    @Override
    public ResponseEntity<RouteDto> getRouteById(Integer id) {
        return null;
    }

    @Override
    public ResponseEntity<Void> createRoute(CreateRouteDto createRouteDto) {
        return null;
    }

    @Override
    public ResponseEntity<RouteDto> updateRoute(UpdateRouteDto updateRouteDto) {
        return null;
    }

    @Override
    public ResponseEntity<Void> completeRoute(CompleteRouteDto completeRouteDto) {
        return null;
    }

    @Override
    public ResponseEntity<Void> deleteRoute(Integer id) {
        return null;
    }
}
