package org.didiermej.logistic_fleet.vehicles.infrastructure.database.mapper;

import org.didiermej.logistic_fleet.vehicles.domain.entity.MonthlyMaintenanceCost;
import org.didiermej.logistic_fleet.vehicles.infrastructure.database.entity.MonthlyMaintenanceCostJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface MonthlyMaintenanceCostEntityMapper {
    MonthlyMaintenanceCost mapToMonthlyMaintenanceCost(MonthlyMaintenanceCostJpaEntity jpaEntity);

    MonthlyMaintenanceCostJpaEntity mapToMonthlyMaintenanceCostJpaEntity (MonthlyMaintenanceCost monthlyMaintenanceCost);
}