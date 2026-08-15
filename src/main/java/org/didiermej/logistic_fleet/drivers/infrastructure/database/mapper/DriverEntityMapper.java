package org.didiermej.logistic_fleet.drivers.infrastructure.database.mapper;

import org.didiermej.logistic_fleet.drivers.domain.entity.Driver;
import org.didiermej.logistic_fleet.drivers.infrastructure.database.entity.DriverJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface DriverEntityMapper {
    @Mapping(target = "licenseList", ignore = true)
    DriverJpaEntity mapToDriverJpaEntity (Driver driver);

    @Mapping(target = "licenseList", ignore = true)
    Driver mapToDriver (DriverJpaEntity driverJpaEntity);
}
