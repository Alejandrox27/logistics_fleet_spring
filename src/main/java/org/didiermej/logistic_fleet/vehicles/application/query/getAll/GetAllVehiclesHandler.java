package org.didiermej.logistic_fleet.vehicles.application.query.getAll;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.RequestHandler;
import org.didiermej.logistic_fleet.vehicles.domain.entity.Vehicle;
import org.didiermej.logistic_fleet.vehicles.domain.port.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetAllVehiclesHandler implements RequestHandler<GetAllVehiclesRequest, GetAllVehiclesResponse> {

    private final VehicleRepository vehicleRepository;

    @Override
    public GetAllVehiclesResponse handle(GetAllVehiclesRequest request) {
        List<Vehicle> vehicleList = vehicleRepository.findAll(
                request.getBrand(),
                request.getNumberPlate(),
                request.getModel(),
                request.getStatus(),
                request.getPage(),
                request.getSize(),
                request.getSortBy()
        );

        return GetAllVehiclesResponse.builder()
                .vehicles(vehicleList)
                .build();
    }

    @Override
    public Class<GetAllVehiclesRequest> getRequestType() {
        return GetAllVehiclesRequest.class;
    }
}
