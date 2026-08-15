package org.didiermej.logistic_fleet.drivers.application.query.getLicensesFromDriver;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.drivers.domain.entity.DriverLicense;
import org.didiermej.logistic_fleet.drivers.domain.port.DriverLicenseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetLicensesHandler implements RequestHandler<GetLicensesRequest, GetLicensesResponse> {
    private final DriverLicenseRepository driverLicenseRepository;

    @Override
    public GetLicensesResponse handle(GetLicensesRequest request) {
        List<DriverLicense> licenses = driverLicenseRepository.findByDriverId(request.getDriverId());

        return GetLicensesResponse.builder()
                .licenses(licenses)
                .build();
    }

    @Override
    public Class<GetLicensesRequest> getRequestType() {
        return GetLicensesRequest.class;
    }
}
