package org.didiermej.logistic_fleet.vehicles.application.query.getAll;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;
import org.didiermej.logistic_fleet.vehicles.domain.enums.VehicleStatus;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GetAllVehiclesRequest implements Request<GetAllVehiclesResponse> {
    private String brand;
    private String numberPlate;
    private Short model;
    private VehicleStatus status;
    private int page;
    private int size;
    private String sortBy;
}
