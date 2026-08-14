package org.didiermej.logistic_fleet.drivers.domain.entity;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LicenseCategory {
    private Integer idCategory;
    private String categoryName;
}
