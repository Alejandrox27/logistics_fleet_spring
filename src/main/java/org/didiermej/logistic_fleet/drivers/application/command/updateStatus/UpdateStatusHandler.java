package org.didiermej.logistic_fleet.drivers.application.command.updateStatus;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.drivers.domain.entity.Driver;
import org.didiermej.logistic_fleet.drivers.domain.port.DriverRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateStatusHandler implements RequestHandler<UpdateStatusRequest, UpdateStatusResponse> {
    private final DriverRepository driverRepository;

    @Override
    public UpdateStatusResponse handle(UpdateStatusRequest request) {
        Driver driver = driverRepository.findById(request.getDriverId())
                .orElseThrow(() -> new RuntimeException("The user with id " + request.getDriverId() + " doesnt exists") );

        driver.setDriverStatus(request.getDriverStatus());

        Driver savedDriver = driverRepository.save(driver);

        return UpdateStatusResponse.builder()
                .driver(savedDriver)
                .build();
    }

    @Override
    public Class<UpdateStatusRequest> getRequestType() {
        return UpdateStatusRequest.class;
    }
}
