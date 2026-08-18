package org.didiermej.logistic_fleet.drivers.infrastructure.api.mapper;

import org.didiermej.logistic_fleet.drivers.application.command.addLicense.AddLicenseRequest;
import org.didiermej.logistic_fleet.drivers.application.command.create.CreateDriverRequest;

import org.didiermej.logistic_fleet.drivers.application.command.update.UpdateDriverRequest;
import org.didiermej.logistic_fleet.drivers.domain.entity.Driver;
import org.didiermej.logistic_fleet.drivers.domain.entity.DriverLicense;
import org.didiermej.logistic_fleet.drivers.domain.entity.LicenseCategory;
import org.didiermej.logistic_fleet.drivers.infrastructure.api.dto.request.AddLicenseDto;
import org.didiermej.logistic_fleet.drivers.infrastructure.api.dto.request.CreateDriverDto;
import org.didiermej.logistic_fleet.drivers.infrastructure.api.dto.request.UpdateDriverDto;
import org.didiermej.logistic_fleet.drivers.infrastructure.api.dto.response.DriverDto;
import org.didiermej.logistic_fleet.drivers.infrastructure.api.dto.response.DriverLicenseDto;
import org.didiermej.logistic_fleet.drivers.infrastructure.api.dto.response.LicenseCategoryDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface DriverMapper {
    CreateDriverRequest mapToCreateDriverRequest(CreateDriverDto createDriverDto);

    UpdateDriverRequest mapToUpdateDriverRequest(UpdateDriverDto updateDriverDto);

    AddLicenseRequest mapToAddLicenseRequest (AddLicenseDto addLicenseDto);

    DriverLicenseDto mapToDriverLicenseDto (DriverLicense driverLicense);

    LicenseCategoryDto mapToLicenseCategoryDto (LicenseCategory licenseCategory);

    DriverDto mapToDriverDto (Driver driver);
}
