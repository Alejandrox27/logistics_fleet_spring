package org.didiermej.logistic_fleet.drivers.application.command.addLicense;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.drivers.domain.entity.DriverLicense;
import org.didiermej.logistic_fleet.drivers.domain.port.DriverLicenseRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AddLicenseHandler implements RequestHandler<AddLicenseRequest, AddLicenseResponse> {
    private final DriverLicenseRepository driverLicenseRepository;

    @Override
    public AddLicenseResponse handle(AddLicenseRequest request) {
        DriverLicense driverLicense = DriverLicense.builder()
                .idDriver(request.getDriverId())
                .idCategory(request.getCategoryId())
                .description(request.getDescription())
                .issueDate(request.getIssueDate())
                .expiryDate(request.getExpiryDate())
                .build();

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
