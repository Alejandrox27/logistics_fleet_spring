package org.didiermej.logistic_fleet.drivers.application.query.getLicensesFromDriver;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.drivers.domain.entity.DriverLicense;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class GetLicensesResponse {
    private List<DriverLicense> licenses;
}
