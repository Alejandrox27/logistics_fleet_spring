package org.didiermej.logistic_fleet.vehicles.infrastructure.database.repository;

import org.didiermej.logistic_fleet.vehicles.infrastructure.database.entity.VehicleJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VehicleSpringDataRepository extends JpaRepository<VehicleJpaEntity, Integer> {
    Optional<VehicleJpaEntity> findByNumberPlate (String numberPlate);
}
