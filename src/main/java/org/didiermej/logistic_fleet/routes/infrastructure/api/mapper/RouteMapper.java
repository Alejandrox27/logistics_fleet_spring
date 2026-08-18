package org.didiermej.logistic_fleet.routes.infrastructure.api.mapper;

import org.didiermej.logistic_fleet.routes.application.command.completeRoute.CompleteRouteRequest;
import org.didiermej.logistic_fleet.routes.application.command.create.CreateRouteRequest;
import org.didiermej.logistic_fleet.routes.application.command.update.UpdateRouteRequest;
import org.didiermej.logistic_fleet.routes.domain.entity.Route;
import org.didiermej.logistic_fleet.routes.infrastructure.api.dto.request.CompleteRouteDto;
import org.didiermej.logistic_fleet.routes.infrastructure.api.dto.request.CreateRouteDto;
import org.didiermej.logistic_fleet.routes.infrastructure.api.dto.request.UpdateRouteDto;
import org.didiermej.logistic_fleet.routes.infrastructure.api.dto.response.RouteDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.ERROR, unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface RouteMapper {
    CreateRouteRequest mapToCreateRouteRequest(CreateRouteDto createRouteDto);

    UpdateRouteRequest mapToUpdateRouteRequest (UpdateRouteDto updateRouteDto);

    CompleteRouteRequest mapToCompleteRouteRequest (CompleteRouteDto completeRouteDto);

    RouteDto mapToRouteDto (Route route);

}
