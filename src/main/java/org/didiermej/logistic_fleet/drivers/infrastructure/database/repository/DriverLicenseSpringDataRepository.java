package org.didiermej.logistic_fleet.drivers.infrastructure.database.repository;

import org.didiermej.logistic_fleet.drivers.infrastructure.database.entity.DriverLicenseJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DriverLicenseSpringDataRepository extends JpaRepository<DriverLicenseJpaEntity, Integer> {
    List<DriverLicenseJpaEntity> findByDriverIdDriver(Integer idDriver);
}
