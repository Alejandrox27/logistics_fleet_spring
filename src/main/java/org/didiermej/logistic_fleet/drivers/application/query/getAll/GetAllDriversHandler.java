package org.didiermej.logistic_fleet.drivers.application.query.getAll;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.drivers.domain.entity.Driver;
import org.didiermej.logistic_fleet.drivers.domain.port.DriverRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetAllDriversHandler implements RequestHandler<GetAllDriversRequest, GetAllDriversResponse> {

    private final DriverRepository driverRepository;

    @Override
    public GetAllDriversResponse handle(GetAllDriversRequest request) {
        List<Driver> drivers = driverRepository.findAll(
                request.getName(),
                request.getLastName(),
                request.getStatus(),
                request.getPage(),
                request.getSize(),
                request.getSortBy()
        );

        return GetAllDriversResponse.builder()
                .drivers(drivers)
                .build();
    }

    @Override
    public Class<GetAllDriversRequest> getRequestType() {
        return GetAllDriversRequest.class;
    }
}
