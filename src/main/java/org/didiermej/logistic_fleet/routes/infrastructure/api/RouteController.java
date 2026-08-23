package org.didiermej.logistic_fleet.routes.infrastructure.api;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Mediator;
import org.didiermej.logistic_fleet.routes.application.command.update.UpdateRouteResponse;
import org.didiermej.logistic_fleet.routes.application.query.getAll.GetAllRoutesRequest;
import org.didiermej.logistic_fleet.routes.application.query.getAll.GetAllRoutesResponse;
import org.didiermej.logistic_fleet.routes.application.query.getById.GetRouteByIdRequest;
import org.didiermej.logistic_fleet.routes.application.query.getById.GetRouteByIdResponse;
import org.didiermej.logistic_fleet.routes.application.command.delete.DeleteRouteRequest;
import org.didiermej.logistic_fleet.routes.domain.enums.RouteStatus;
import org.didiermej.logistic_fleet.routes.infrastructure.api.dto.request.CompleteRouteDto;
import org.didiermej.logistic_fleet.routes.infrastructure.api.dto.request.CreateRouteDto;
import org.didiermej.logistic_fleet.routes.infrastructure.api.dto.request.UpdateRouteDto;
import org.didiermej.logistic_fleet.routes.infrastructure.api.dto.response.RouteDto;
import org.didiermej.logistic_fleet.routes.infrastructure.api.mapper.RouteMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class RouteController implements RouteApi{
    private final Mediator mediator;
    private final RouteMapper routeMapper;

    @Override
    public ResponseEntity<List<RouteDto>> getAllRoutes(String origin, String destination, LocalDate travelDate, RouteStatus status,
            LocalDate startDate, LocalDate endDate, int page, int size, String sortBy) {
        GetAllRoutesResponse response = mediator.dispatch(new GetAllRoutesRequest(
                origin,
                destination,
                travelDate,
                status,
                startDate,
                endDate,
                page,
                size,
                sortBy
        ));

        List<RouteDto> routeDtoList = response.getRoutes()
                .stream()
                .map(routeMapper::mapToRouteDto)
                .toList();

        return ResponseEntity.ok(routeDtoList);
    }

    @Override
    public ResponseEntity<RouteDto> getRouteById(Integer id) {
        GetRouteByIdResponse response = mediator.dispatch(new GetRouteByIdRequest(id));

        RouteDto routeDto = routeMapper.mapToRouteDto(response.getRoute());

        return ResponseEntity.ok(routeDto);
    }

    @Override
    public ResponseEntity<Void> createRoute(CreateRouteDto createRouteDto) {
        mediator.dispatch(routeMapper.mapToCreateRouteRequest(createRouteDto));

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @Override
    public ResponseEntity<RouteDto> updateRoute(UpdateRouteDto updateRouteDto) {
        UpdateRouteResponse response = mediator.dispatch(routeMapper.mapToUpdateRouteRequest(updateRouteDto));

        RouteDto routeDto = routeMapper.mapToRouteDto(response.getRoute());

        return ResponseEntity.ok(routeDto);
    }

    @Override
    public ResponseEntity<Void> completeRoute(CompleteRouteDto completeRouteDto) {
        mediator.dispatch(routeMapper.mapToCompleteRouteRequest(completeRouteDto));

        return ResponseEntity.ok().build();
    }

    @Override
    public ResponseEntity<Void> deleteRoute(Integer id) {
        mediator.dispatchAsync(new DeleteRouteRequest(id));

        return ResponseEntity.accepted().build();
    }
}
