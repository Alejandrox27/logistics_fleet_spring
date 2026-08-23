package org.didiermej.logistic_fleet.vehicles.infrastructure.database;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.vehicles.domain.entity.Vehicle;
import org.didiermej.logistic_fleet.vehicles.domain.enums.VehicleStatus;
import org.didiermej.logistic_fleet.vehicles.domain.exception.VehicleNotFoundException;
import org.didiermej.logistic_fleet.vehicles.domain.port.VehicleRepository;
import org.didiermej.logistic_fleet.vehicles.infrastructure.database.entity.VehicleJpaEntity;
import org.didiermej.logistic_fleet.vehicles.infrastructure.database.mapper.VehicleEntityMapper;
import org.didiermej.logistic_fleet.vehicles.infrastructure.database.repository.VehicleSpringDataRepository;
import org.didiermej.logistic_fleet.vehicles.infrastructure.database.specification.VehicleSpecification;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class VehicleRepositoryImpl implements VehicleRepository {
    private final VehicleSpringDataRepository vehicleSpringDataRepository;
    private final VehicleEntityMapper vehicleEntityMapper;

    @CacheEvict(value = "vehicles", allEntries = true)
    @Override
    public Vehicle save(Vehicle vehicle) {
        VehicleJpaEntity vehicleJpaEntity = vehicleEntityMapper.mapToVehicleJpaEntity(vehicle);
        VehicleJpaEntity savedVehicle = vehicleSpringDataRepository.save(vehicleJpaEntity);
        return vehicleEntityMapper.mapToVehicle(savedVehicle);
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "vehicles", key = "#id", unless = "#result == null || !#result.isPresent()")
    @Override
    public Optional<Vehicle> findById(Integer id) {
        VehicleJpaEntity vehicleJpaEntity = vehicleSpringDataRepository.findById(id)
                .orElseThrow(() -> new VehicleNotFoundException(id));
        return Optional.of(vehicleEntityMapper.mapToVehicle(vehicleJpaEntity));
    }

    @Transactional(readOnly = true)
    @Cacheable(
            value = "vehicles",
            key = "'b-' + #brand + '-np-' + #numberPlate + '-m-' + #model + '-st-' + #status + '-p-' + #page + '-s-' + #size + '-sort-' + #sortBy"
    )
    @Override
    public List<Vehicle> findAll(String brand, String numberPlate, Short model, VehicleStatus status,
                                 int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));

        Specification<VehicleJpaEntity> spec = Specification
                .where(VehicleSpecification.hasBrand(brand))
                .and(VehicleSpecification.hasNumberPlate(numberPlate))
                .and(VehicleSpecification.hasModel(model))
                .and(VehicleSpecification.hasStatus(status));

        List<VehicleJpaEntity> vehicleJpaEntityList = vehicleSpringDataRepository.findAll(spec, pageable).getContent();

        return vehicleJpaEntityList.stream().map(vehicleEntityMapper::mapToVehicle).toList();
    }

    @CacheEvict(value = "vehicles", allEntries = true)
    @Override
    public void deleteById(Integer id) {
        vehicleSpringDataRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "vehicles", key = "#numberPlate", unless = "#result == null || !#result.isPresent()")
    @Override
    public Optional<Vehicle> findByNumberPlate(String numberPlate) {
        Optional<VehicleJpaEntity> vehicleJpaEntity = vehicleSpringDataRepository.findByNumberPlate(numberPlate);
        return Optional.ofNullable(vehicleEntityMapper.mapToVehicle(vehicleJpaEntity.orElse(null)));
    }

    @CacheEvict(value = "vehicles", allEntries = true)
    @Override
    public Vehicle changeStatus(Integer vehicleId, VehicleStatus status) {
        VehicleJpaEntity vehicleJpaEntity = vehicleSpringDataRepository.findById(vehicleId)
                .orElseThrow(() -> new VehicleNotFoundException(vehicleId));
        vehicleJpaEntity.setStatus(status);
        VehicleJpaEntity savedVehicle = vehicleSpringDataRepository.save(vehicleJpaEntity);
        return vehicleEntityMapper.mapToVehicle(savedVehicle);
    }
}
