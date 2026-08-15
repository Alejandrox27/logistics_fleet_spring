package org.didiermej.logistic_fleet.drivers.application.command.delete;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Request;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DeleteDriverRequest implements Request<Void> {
    private Integer driverId;
}
