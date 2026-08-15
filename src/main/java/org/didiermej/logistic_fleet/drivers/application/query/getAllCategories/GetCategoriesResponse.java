package org.didiermej.logistic_fleet.drivers.application.query.getAllCategories;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.drivers.domain.entity.LicenseCategory;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetCategoriesResponse {
    private List<LicenseCategory> categories;
}
