package org.didiermej.logistic_fleet.drivers.infrastructure.database;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.drivers.domain.entity.Driver;
import org.didiermej.logistic_fleet.drivers.domain.port.DriverRepository;
import org.didiermej.logistic_fleet.drivers.infrastructure.database.entity.DriverJpaEntity;
import org.didiermej.logistic_fleet.drivers.infrastructure.database.mapper.ProductEntityMapper;
import org.didiermej.logistic_fleet.drivers.infrastructure.database.repository.DriverSpringDataRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class DriverRepositoryImpl implements DriverRepository {

    private final DriverSpringDataRepository driverSpringDataRepository;
    private final ProductEntityMapper productEntityMapper;

    @Override
    public Driver save(Driver driver) {
        DriverJpaEntity driverJpaEntity = productEntityMapper.mapToDriverJpaEntity(driver);

        DriverJpaEntity driverSaved = driverSpringDataRepository.save(driverJpaEntity);

        return productEntityMapper.mapToDriver(driverSaved);
    }

    @Override
    public Optional<Driver> findById(Integer id) {
        Optional<DriverJpaEntity> driverJpaEntity = driverSpringDataRepository.findById(id);

        return Optional.ofNullable(productEntityMapper.mapToDriver(driverJpaEntity.orElse(null)));

    }

    @Override
    public List<Driver> findAll() {
        List<DriverJpaEntity> driverJpaEntities = driverSpringDataRepository.findAll();

        return driverJpaEntities.stream()
                .map(productEntityMapper::mapToDriver)
                .toList();

    }

    @Override
    public void deleteById(Integer id) {
        driverSpringDataRepository.deleteById(id);
    }

    @Override
    public boolean existsByNumIdentification(Integer numIdentification) {
        return driverSpringDataRepository.existsByNumIdentification(numIdentification);
    }
}
