package org.didiermej.logistic_fleet.drivers.application.command.updateStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.drivers.domain.entity.Driver;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UpdateStatusResponse {
    private Driver driver;
}
