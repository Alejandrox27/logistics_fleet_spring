package org.didiermej.logistic_fleet.routes.infrastructure.database.mapper;

import org.didiermej.logistic_fleet.drivers.infrastructure.database.mapper.DriverEntityMapper;
import org.didiermej.logistic_fleet.routes.domain.entity.Route;
import org.didiermej.logistic_fleet.routes.infrastructure.database.entity.RouteJpaEntity;
import org.didiermej.logistic_fleet.vehicles.infrastructure.database.mapper.VehicleEntityMapper;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        uses = {DriverEntityMapper.class, VehicleEntityMapper.class},
        unmappedTargetPolicy = ReportingPolicy.ERROR,
        unmappedSourcePolicy = ReportingPolicy.IGNORE
)
public interface RouteEntityMapper {
    RouteJpaEntity mapToRouteJpaEntity (Route route);

    Route mapToRoute (RouteJpaEntity routeJpaEntity);
}
