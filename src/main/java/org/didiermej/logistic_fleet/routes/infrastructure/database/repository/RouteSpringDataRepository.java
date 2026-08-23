package org.didiermej.logistic_fleet.routes.infrastructure.database.repository;


import org.didiermej.logistic_fleet.drivers.infrastructure.database.entity.DriverJpaEntity;
import org.didiermej.logistic_fleet.routes.infrastructure.database.entity.RouteJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;

public interface RouteSpringDataRepository extends JpaRepository<RouteJpaEntity, Integer>, JpaSpecificationExecutor<RouteJpaEntity> {
    @Procedure(procedureName = "create_route")
    void createRoute (
            @Param("p_origin") String origin,
            @Param("p_destination") String destination,
            @Param("p_id_vehicle") Integer idVehicle,
            @Param("p_id_driver") Integer idDriver,
            @Param("p_travel_date") LocalDate travelDate,
            @Param("p_distance") Double distance
    );

    @Procedure(procedureName = "complete_route")
    void completeRoute(
            @Param("p_id_route") Integer idRoute,
            @Param("p_fuel_consumed") Double fuelConsumed,
            @Param("p_distance") Double distance
    );
}
