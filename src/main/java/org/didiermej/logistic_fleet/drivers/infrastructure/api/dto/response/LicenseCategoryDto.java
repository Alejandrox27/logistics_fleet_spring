package org.didiermej.logistic_fleet.drivers.infrastructure.api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LicenseCategoryDto {
    private Integer idCategory;
    private String categoryName;
}
