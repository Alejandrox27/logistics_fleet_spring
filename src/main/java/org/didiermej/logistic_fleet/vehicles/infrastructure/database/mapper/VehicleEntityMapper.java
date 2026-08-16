package org.didiermej.logistic_fleet.vehicles.infrastructure.database.mapper;

import org.didiermej.logistic_fleet.vehicles.domain.entity.Vehicle;
import org.didiermej.logistic_fleet.vehicles.infrastructure.database.entity.VehicleJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.ERROR, unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface VehicleEntityMapper {
    VehicleJpaEntity mapToVehicleJpaEntity(Vehicle vehicle);

    Vehicle mapToVehicle (VehicleJpaEntity vehicleJpaEntity);
}
