package org.didiermej.logistic_fleet.drivers.infrastructure.database.repository;

import org.didiermej.logistic_fleet.drivers.infrastructure.database.entity.DriverJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface DriverSpringDataRepository
        extends JpaRepository<DriverJpaEntity, Integer>,
                JpaSpecificationExecutor<DriverJpaEntity> {
    boolean existsByNumIdentification(Integer numIdentification);
}
