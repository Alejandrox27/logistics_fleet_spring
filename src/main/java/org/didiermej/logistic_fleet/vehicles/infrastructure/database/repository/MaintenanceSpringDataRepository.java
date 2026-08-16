package org.didiermej.logistic_fleet.vehicles.infrastructure.database.repository;

import org.didiermej.logistic_fleet.vehicles.infrastructure.database.entity.MaintenanceJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MaintenanceSpringDataRepository extends JpaRepository<MaintenanceJpaEntity, Integer> {
    List<MaintenanceJpaEntity> findByVehicleIdVehicle (Integer IdVehicle);

    @Procedure(procedureName = "register_maintenance")
    void registerMaintenance (
            @Param("p_id_vehicle") Integer idVehicle,
            @Param("p_cost") Double cost,
            @Param("p_description") String description
    );

    @Procedure(procedureName = "finish_maintenance")
    void finishMaintenance (
            @Param("p_id_vehicle") Integer idVehicle
    );
}
