package org.didiermej.logistic_fleet.drivers.infrastructure.api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.drivers.domain.enums.DriverStatus;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DriverDto {
    private Integer idDriver;
    private Integer numIdentification;
    private String name;
    private String lastName;
    private String secondLastName;
    private LocalDate contratationDate;
    private DriverStatus driverStatus;
}
