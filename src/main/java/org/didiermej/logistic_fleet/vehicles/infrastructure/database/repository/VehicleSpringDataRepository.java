package org.didiermej.logistic_fleet.vehicles.infrastructure.database.repository;

import org.didiermej.logistic_fleet.vehicles.infrastructure.database.entity.VehicleJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface VehicleSpringDataRepository extends JpaRepository<VehicleJpaEntity, Integer>, JpaSpecificationExecutor<VehicleJpaEntity> {
    Optional<VehicleJpaEntity> findByNumberPlate (String numberPlate);
}
