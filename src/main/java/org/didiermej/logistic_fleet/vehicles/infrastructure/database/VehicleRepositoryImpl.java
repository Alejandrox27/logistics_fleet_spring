package org.didiermej.logistic_fleet.vehicles.infrastructure.database;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.vehicles.domain.entity.Vehicle;
import org.didiermej.logistic_fleet.vehicles.domain.port.VehicleRepository;
import org.didiermej.logistic_fleet.vehicles.infrastructure.database.entity.VehicleJpaEntity;
import org.didiermej.logistic_fleet.vehicles.infrastructure.database.mapper.VehicleEntityMapper;
import org.didiermej.logistic_fleet.vehicles.infrastructure.database.repository.VehicleSpringDataRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class VehicleRepositoryImpl implements VehicleRepository {
    private final VehicleSpringDataRepository vehicleSpringDataRepository;

    private final VehicleEntityMapper vehicleEntityMapper;

    @Override
    public Vehicle save(Vehicle vehicle) {
        VehicleJpaEntity vehicleJpaEntity = vehicleEntityMapper.mapToVehicleJpaEntity(vehicle);

        VehicleJpaEntity savedVehicle = vehicleSpringDataRepository.save(vehicleJpaEntity);

        return vehicleEntityMapper.mapToVehicle(savedVehicle);
    }

    @Override
    public Optional<Vehicle> findById(Integer id) {
        Optional<VehicleJpaEntity> vehicleJpaEntity = vehicleSpringDataRepository.findById(id);

        return Optional.ofNullable(vehicleEntityMapper.mapToVehicle(vehicleJpaEntity.orElse(null)));
    }

    @Override
    public List<Vehicle> findAll() {
        List<VehicleJpaEntity> vehicleJpaEntityList = vehicleSpringDataRepository.findAll();

        return vehicleJpaEntityList.stream().map(vehicleEntityMapper::mapToVehicle).toList();
    }

    @Override
    public void deleteById(Integer id) {
        vehicleSpringDataRepository.deleteById(id);
    }

    @Override
    public Optional<Vehicle> findByNumberPlate(String numberPlate) {
        Optional<VehicleJpaEntity> vehicleJpaEntity = vehicleSpringDataRepository.findByNumberPlate(numberPlate);

        return Optional.ofNullable(vehicleEntityMapper.mapToVehicle(vehicleJpaEntity.orElse(null)));
    }
}
