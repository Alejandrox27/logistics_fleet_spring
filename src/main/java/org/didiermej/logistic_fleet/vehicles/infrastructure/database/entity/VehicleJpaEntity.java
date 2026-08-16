package org.didiermej.logistic_fleet.vehicles.infrastructure.database.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.didiermej.logistic_fleet.vehicles.domain.enums.FuelType;
import org.didiermej.logistic_fleet.vehicles.domain.enums.VehicleStatus;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
@Table(name = "vehicles")
public class VehicleJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_vehicle")
    private Integer idVehicle;

    @Column(name = "number_plate", nullable = false, length = 7)
    private String numberPlate;

    @Column(name = "brand", nullable = false, length = 50)
    private String brand;

    @Column(name = "model", nullable = false)
    private Short model;

    @Column(name = "load_capacity")
    private Integer loadCapacity;

    @Column(name = "mileage", nullable = false)
    private Integer mileage;

    @Column(name = "axles")
    private Integer axles;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "fuel_type", columnDefinition = "fuel_type")
    private FuelType fuelType;

    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Column(name = "status", columnDefinition = "vehicle_status")
    private VehicleStatus status;
}
