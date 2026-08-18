package org.didiermej.logistic_fleet.routes.application.command.create;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateRouteRequest implements Request<Void> {
    private String origin;
    private String destination;
    private Integer idVehicle;
    private Integer idDriver;
    private LocalDate travelDate;
    private Double distance;
}
