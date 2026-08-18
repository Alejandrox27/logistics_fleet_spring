package org.didiermej.logistic_fleet.drivers.infrastructure.database.mapper;

import org.didiermej.logistic_fleet.drivers.domain.entity.DriverLicense;
import org.didiermej.logistic_fleet.drivers.infrastructure.database.entity.DriverLicenseJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        uses = {DriverEntityMapper.class, LicenseCategoryEntityMapper.class},
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface DriverLicenseEntityMapper {

    @Mapping(target = "category.idCategory", source = "idCategory")
    @Mapping(target = "driver.idDriver", source = "idDriver")
    DriverLicenseJpaEntity mapToDriverLicenseJpaEntity (DriverLicense driverLicense);

    @Mapping(target = "idCategory", source = "category.idCategory")
    @Mapping(target = "idDriver", source = "driver.idDriver")
    DriverLicense mapToDriverLicense (DriverLicenseJpaEntity driverLicenseJpaEntity);
}
