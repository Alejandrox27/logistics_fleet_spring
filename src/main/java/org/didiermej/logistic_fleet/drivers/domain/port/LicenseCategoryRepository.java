package org.didiermej.logistic_fleet.drivers.domain.port;

import org.didiermej.logistic_fleet.drivers.domain.entity.LicenseCategory;

import java.util.List;
import java.util.Optional;

public interface LicenseCategoryRepository {
    List<LicenseCategory> findAll();
    Optional<LicenseCategory> findById(Integer id);
}
