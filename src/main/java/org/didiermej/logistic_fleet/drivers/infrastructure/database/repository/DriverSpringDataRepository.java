package org.didiermej.logistic_fleet.drivers.infrastructure.database.repository;

import org.didiermej.logistic_fleet.drivers.infrastructure.database.entity.DriverJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DriverSpringDataRepository extends JpaRepository<DriverJpaEntity, Integer> {
    boolean existsByNumIdentification(Integer numIdentification);
}
