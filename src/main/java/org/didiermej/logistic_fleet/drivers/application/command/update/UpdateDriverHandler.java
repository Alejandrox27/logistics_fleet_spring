package org.didiermej.logistic_fleet.drivers.application.command.update;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.drivers.domain.entity.Driver;
import org.didiermej.logistic_fleet.drivers.domain.entity.LicenseCategory;
import org.didiermej.logistic_fleet.drivers.domain.exception.DriverNotFoundException;
import org.didiermej.logistic_fleet.drivers.domain.port.DriverRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpdateDriverHandler implements RequestHandler<UpdateDriverRequest, UpdateDriverResponse> {
    private final DriverRepository driverRepository;


    @Override
    public UpdateDriverResponse handle(UpdateDriverRequest request) {

        Driver existingDriver = driverRepository.findById(request.getDriverId())
                .orElseThrow(() -> new DriverNotFoundException(request.getDriverId()));

        existingDriver.setNumIdentification(request.getNumIdentification());
        existingDriver.setName(request.getName());
        existingDriver.setLastName(request.getLastName());
        existingDriver.setSecondLastName(request.getSecondLastName());
        existingDriver.setContratationDate(request.getContratationDate());
        if (request.getDriverStatus() != null) {
            existingDriver.setDriverStatus(request.getDriverStatus());
        }

        Driver savedDriver = driverRepository.save(existingDriver);

        return UpdateDriverResponse.builder()
                .driver(savedDriver)
                .build();
    }

    @Override
    public Class<UpdateDriverRequest> getRequestType() {
        return UpdateDriverRequest.class;
    }
}
