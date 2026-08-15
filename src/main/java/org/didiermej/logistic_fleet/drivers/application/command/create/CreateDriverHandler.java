package org.didiermej.logistic_fleet.drivers.application.command.create;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.drivers.domain.entity.Driver;
import org.didiermej.logistic_fleet.drivers.domain.port.DriverRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateDriverHandler implements RequestHandler<CreateDriverRequest, CreateDriverResponse> {
    private final DriverRepository driverRepository;


    @Override
    public CreateDriverResponse handle(CreateDriverRequest request) {
        Driver driver = Driver.builder()
                .numIdentification(request.getNumIdentification())
                .name(request.getName())
                .lastName(request.getLastName())
                .secondLastName(request.getSecondLastName())
                .contratationDate(request.getContratationDate())
                .driverStatus(request.getDriverStatus())
                .build();

        Driver savedDriver = driverRepository.save(driver);

        return CreateDriverResponse.builder()
                .driver(savedDriver)
                .build();
    }

    @Override
    public Class<CreateDriverRequest> getRequestType() {
        return CreateDriverRequest.class;
    }
}
