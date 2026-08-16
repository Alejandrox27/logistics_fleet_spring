package org.didiermej.logistic_fleet.vehicles.application.query.getById;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.vehicles.domain.entity.Vehicle;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetVehicleByIdResponse {
    private Vehicle vehicle;
}
