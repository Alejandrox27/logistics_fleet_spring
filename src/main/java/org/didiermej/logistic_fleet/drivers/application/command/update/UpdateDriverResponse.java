package org.didiermej.logistic_fleet.drivers.application.command.update;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.drivers.domain.entity.Driver;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateDriverResponse {
    private Driver driver;
}
