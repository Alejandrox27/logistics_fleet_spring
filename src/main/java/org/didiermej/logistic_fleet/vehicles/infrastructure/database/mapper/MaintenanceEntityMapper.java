package org.didiermej.logistic_fleet.vehicles.infrastructure.database.mapper;

import org.didiermej.logistic_fleet.vehicles.domain.entity.Maintenance;
import org.didiermej.logistic_fleet.vehicles.infrastructure.database.entity.MaintenanceJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface MaintenanceEntityMapper {
    @Mapping(target = "vehicle.idVehicle", source = "idVehicle")
    MaintenanceJpaEntity mapToMaintenanceJpaEntity (Maintenance maintenance);

    @Mapping(target = "idVehicle", source = "vehicle.idVehicle")
    Maintenance mapToMaintenance (MaintenanceJpaEntity maintenanceJpaEntity);
}
