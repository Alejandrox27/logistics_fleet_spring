package org.didiermej.logistic_fleet.vehicles.infrastructure.api.mapper;

import org.didiermej.logistic_fleet.vehicles.application.command.registerMaintenance.RegisterMaintenanceRequest;
import org.didiermej.logistic_fleet.vehicles.domain.entity.Maintenance;
import org.didiermej.logistic_fleet.vehicles.domain.entity.MonthlyMaintenanceCost;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.maintenances.request.RegisterMaintenanceDto;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.maintenances.response.MaintenanceDto;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.maintenances.response.MonthlyMaintenanceCostDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.ERROR, unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface MaintenanceMapper {
    RegisterMaintenanceRequest mapToRegisterMaintenanceRequest (RegisterMaintenanceDto registerMaintenanceDto);

    MonthlyMaintenanceCostDto mapToMonthlyMaintenanceCostDto (MonthlyMaintenanceCost monthlyMaintenanceCost);

    MaintenanceDto mapToMaintenanceDto (Maintenance maintenance);

}
