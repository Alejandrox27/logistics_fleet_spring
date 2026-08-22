package org.didiermej.logistic_fleet.vehicles.infrastructure.database;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.vehicles.domain.entity.Maintenance;
import org.didiermej.logistic_fleet.vehicles.domain.entity.MonthlyMaintenanceCost;
import org.didiermej.logistic_fleet.vehicles.domain.port.MaintenanceRepository;
import org.didiermej.logistic_fleet.vehicles.infrastructure.database.entity.MaintenanceJpaEntity;
import org.didiermej.logistic_fleet.vehicles.infrastructure.database.entity.MonthlyMaintenanceCostJpaEntity;
import org.didiermej.logistic_fleet.vehicles.infrastructure.database.mapper.MaintenanceEntityMapper;
import org.didiermej.logistic_fleet.vehicles.infrastructure.database.mapper.MonthlyMaintenanceCostEntityMapper;
import org.didiermej.logistic_fleet.vehicles.infrastructure.database.repository.MaintenanceSpringDataRepository;
import org.didiermej.logistic_fleet.vehicles.infrastructure.database.repository.MonthlyMaintenanceCostJpaRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class MaintenanceRepositoryImpl implements MaintenanceRepository {
    private final MaintenanceSpringDataRepository maintenanceSpringDataRepository;
    private final MonthlyMaintenanceCostJpaRepository monthlyMaintenanceCostJpaRepository;
    private final MaintenanceEntityMapper maintenanceEntityMapper;
    private final MonthlyMaintenanceCostEntityMapper monthlyMaintenanceCostEntityMapper;

    @Transactional(readOnly = true)
    @Cacheable(value = "maintenances", key = "#vehicleId")
    @Override
    public List<Maintenance> findByVehicleId(Integer vehicleId) {
        List<MaintenanceJpaEntity> maintenanceJpaEntityList = maintenanceSpringDataRepository.findByVehicleIdVehicle(vehicleId);
        return maintenanceJpaEntityList.stream().map(maintenanceEntityMapper::mapToMaintenance).toList();
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "maintenance-by-id", key = "#maintenanceId", unless = "#result == null || !#result.isPresent()")
    @Override
    public Optional<Maintenance> findById(Integer maintenanceId) {
        Optional<MaintenanceJpaEntity> maintenanceJpaEntity = maintenanceSpringDataRepository.findById(maintenanceId);
        return Optional.ofNullable(maintenanceEntityMapper.mapToMaintenance(maintenanceJpaEntity.orElse(null)));
    }

    @Caching(evict = {
            @CacheEvict(value = "maintenances", allEntries = true),
            @CacheEvict(value = "maintenance-by-id", allEntries = true)
    })
    @Transactional
    @Override
    public void registerMaintenance(Integer idVehicle, Double cost, String description) {
        maintenanceSpringDataRepository.registerMaintenance(idVehicle, cost, description);
    }

    @Caching(evict = {
            @CacheEvict(value = "maintenances", allEntries = true),
            @CacheEvict(value = "maintenance-by-id", allEntries = true)
    })
    @Transactional
    @Override
    public void finishMaintenance(Integer idVehicle) {
        maintenanceSpringDataRepository.finishMaintenance(idVehicle);
    }

    @Caching(evict = {
            @CacheEvict(value = "maintenances", allEntries = true),
            @CacheEvict(value = "maintenance-by-id", allEntries = true)
    })
    @Override
    public void deleteMaintenanceById(Integer idMaintenance) {
        maintenanceSpringDataRepository.deleteById(idMaintenance);
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "monthly-maintenance-cost", key = "'all'")
    @Override
    public List<MonthlyMaintenanceCost> getMonthlyMaintenanceCost() {
        List<MonthlyMaintenanceCostJpaEntity> monthlyMaintenanceCostJpaEntityList = monthlyMaintenanceCostJpaRepository.findAll();
        return monthlyMaintenanceCostJpaEntityList.stream().map(monthlyMaintenanceCostEntityMapper::mapToMonthlyMaintenanceCost).toList();
    }
}
