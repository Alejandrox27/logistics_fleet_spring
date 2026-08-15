package org.didiermej.logistic_fleet.drivers.application.query.getById;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.drivers.domain.entity.Driver;
import org.didiermej.logistic_fleet.drivers.domain.port.DriverRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GetDriverByIdHandler implements RequestHandler<GetDriverByIdRequest, GetDriverByIdResponse> {
    private final DriverRepository driverRepository;

    @Override
    public GetDriverByIdResponse handle(GetDriverByIdRequest request) {
        Driver driver = driverRepository.findById(request.getDriverId())
                .orElseThrow(() -> new RuntimeException("Driver not found with id: " + request.getDriverId()));

        return GetDriverByIdResponse.builder()
                .driver(driver)
                .build();
    }

    @Override
    public Class<GetDriverByIdRequest> getRequestType() {
        return GetDriverByIdRequest.class;
    }
}
