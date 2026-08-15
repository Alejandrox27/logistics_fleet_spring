package org.didiermej.logistic_fleet.drivers.infrastructure.database.mapper;

import org.didiermej.logistic_fleet.drivers.domain.entity.DriverLicense;
import org.didiermej.logistic_fleet.drivers.domain.entity.LicenseCategory;
import org.didiermej.logistic_fleet.drivers.infrastructure.database.entity.DriverLicenseJpaEntity;
import org.didiermej.logistic_fleet.drivers.infrastructure.database.entity.LicenseCategoryJpaEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface LicenseCategoryEntityMapper {
    LicenseCategoryJpaEntity mapToLicensesCategoryJpaEntity (LicenseCategory licenseCategory);

    LicenseCategory mapToLicenseCategory (LicenseCategoryJpaEntity licenseCategoryJpaEntity);
}
