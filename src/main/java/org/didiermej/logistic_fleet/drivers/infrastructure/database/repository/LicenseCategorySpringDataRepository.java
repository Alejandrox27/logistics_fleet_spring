package org.didiermej.logistic_fleet.drivers.infrastructure.database.repository;

import org.didiermej.logistic_fleet.drivers.infrastructure.database.entity.LicenseCategoryJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LicenseCategorySpringDataRepository extends JpaRepository<LicenseCategoryJpaEntity, Integer> {
}
