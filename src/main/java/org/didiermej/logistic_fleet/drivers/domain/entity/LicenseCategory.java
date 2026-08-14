package org.didiermej.logistic_fleet.drivers.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LicenseCategory {
    private Integer idCategory;
    private String categoryName;
}
