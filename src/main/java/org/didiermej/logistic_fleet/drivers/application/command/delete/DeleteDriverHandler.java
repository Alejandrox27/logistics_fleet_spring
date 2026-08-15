package org.didiermej.logistic_fleet.drivers.application.command.delete;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.drivers.domain.port.DriverRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DeleteDriverHandler implements RequestHandler<DeleteDriverRequest, Void> {
    private final DriverRepository driverRepository;

    @Override
    public Void handle(DeleteDriverRequest request) {
        driverRepository.deleteById(request.getDriverId());

        return null;
    }

    @Override
    public Class<DeleteDriverRequest> getRequestType() {
        return DeleteDriverRequest.class;
    }
}
