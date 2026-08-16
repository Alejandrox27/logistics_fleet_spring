package org.didiermej.logistic_fleet.vehicles.infrastructure.database.repository;


import org.didiermej.logistic_fleet.vehicles.infrastructure.database.entity.MonthlyMaintenanceCostId;
import org.didiermej.logistic_fleet.vehicles.infrastructure.database.entity.MonthlyMaintenanceCostJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MonthlyMaintenanceCostJpaRepository extends JpaRepository<MonthlyMaintenanceCostJpaEntity, MonthlyMaintenanceCostId> {
}