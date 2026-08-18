package org.didiermej.logistic_fleet.drivers.application.command.addLicense;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.drivers.domain.entity.Driver;
import org.didiermej.logistic_fleet.drivers.domain.entity.DriverLicense;
import org.didiermej.logistic_fleet.drivers.domain.entity.LicenseCategory;
import org.didiermej.logistic_fleet.drivers.domain.exception.DriverNotFoundException;
import org.didiermej.logistic_fleet.drivers.domain.exception.LicenseCategoryNotFoundException;
import org.didiermej.logistic_fleet.drivers.domain.port.DriverLicenseRepository;
import org.didiermej.logistic_fleet.drivers.domain.port.DriverRepository;
import org.didiermej.logistic_fleet.drivers.domain.port.LicenseCategoryRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AddLicenseHandler implements RequestHandler<AddLicenseRequest, AddLicenseResponse> {
    private final DriverLicenseRepository driverLicenseRepository;
    private final DriverRepository driverRepository;
    private final LicenseCategoryRepository licenseCategoryRepository;

    @Override
    public AddLicenseResponse handle(AddLicenseRequest request) {
        // 1. Validar que existan y obtener los datos completos del dominio
        Driver driver = driverRepository.findById(request.getDriverId())
                .orElseThrow(() -> new DriverNotFoundException(request.getDriverId()));

        LicenseCategory category = licenseCategoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new LicenseCategoryNotFoundException(request.getCategoryId()));

        // 2. Construir la licencia con los objetos completos
        DriverLicense driverLicense = DriverLicense.builder()
                .driver(driver)
                .category(category)
                .description(request.getDescription())
                .issueDate(request.getIssueDate())
                .expiryDate(request.getExpiryDate())
                .build();

        // 3. Guardar en BD
        DriverLicense savedDriverLicense = driverLicenseRepository.save(driverLicense);

        return AddLicenseResponse.builder()
                .driverLicense(savedDriverLicense)
                .build();
    }

    @Override
    public Class<AddLicenseRequest> getRequestType() {
        return AddLicenseRequest.class;
    }
}
