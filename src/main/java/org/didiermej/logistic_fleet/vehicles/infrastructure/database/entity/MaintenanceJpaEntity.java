package org.didiermej.logistic_fleet.vehicles.infrastructure.database.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "maintenances")
public class MaintenanceJpaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_maintenance")
    private Integer idMaintenance;

    @Column(name = "date", nullable = false)
    private LocalDate date;

    @Column(name = "description", length = 50)
    private String description;

    @Column(name = "maintenance_cost", nullable = false)
    private Double cost;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_vehicle", nullable = false)
    private VehicleJpaEntity vehicle;
}
