package org.didiermej.logistic_fleet.routes.infrastructure.database.mapper;

import org.didiermej.logistic_fleet.routes.domain.entity.Route;
import org.didiermej.logistic_fleet.routes.infrastructure.database.entity.RouteJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.ERROR, unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface RouteEntityMapper {
    @Mapping(target = "vehicle.idVehicle", source = "idVehicle")
    @Mapping(target = "driver.idDriver", source = "idDriver")
    RouteJpaEntity mapToRouteJpaEntity (Route route);

    @Mapping(target = "idVehicle", source = "vehicle.idVehicle")
    @Mapping(target = "idDriver", source = "driver.idDriver")
    Route mapToRoute (RouteJpaEntity routeJpaEntity);
}
