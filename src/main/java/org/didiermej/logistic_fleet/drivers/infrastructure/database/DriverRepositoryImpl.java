package org.didiermej.logistic_fleet.drivers.infrastructure.database;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.drivers.domain.entity.Driver;
import org.didiermej.logistic_fleet.drivers.domain.enums.DriverStatus;
import org.didiermej.logistic_fleet.drivers.domain.port.DriverRepository;
import org.didiermej.logistic_fleet.drivers.infrastructure.database.entity.DriverJpaEntity;
import org.didiermej.logistic_fleet.drivers.infrastructure.database.mapper.DriverEntityMapper;
import org.didiermej.logistic_fleet.drivers.infrastructure.database.repository.DriverSpringDataRepository;
import org.didiermej.logistic_fleet.drivers.infrastructure.database.specification.DriverSpecification;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class DriverRepositoryImpl implements DriverRepository {

    private final DriverSpringDataRepository driverSpringDataRepository;
    private final DriverEntityMapper driverEntityMapper;

    @CacheEvict(value = "drivers", allEntries = true)
    @Override
    public Driver save(Driver driver) {
        DriverJpaEntity driverJpaEntity = driverEntityMapper.mapToDriverJpaEntity(driver);

        DriverJpaEntity driverSaved = driverSpringDataRepository.save(driverJpaEntity);

        return driverEntityMapper.mapToDriver(driverSaved);
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "drivers", key = "#id")
    @Override
    public Optional<Driver> findById(Integer id) {
        Optional<DriverJpaEntity> driverJpaEntity = driverSpringDataRepository.findById(id);

        return Optional.ofNullable(driverEntityMapper.mapToDriver(driverJpaEntity.orElse(null)));

    }

    @Transactional(readOnly = true)
    @Cacheable(
            value = "drivers",
            key = "'n-' + #name + '-ln-' + #lastName + '-st-' + #status + '-p-' + #page + '-s-' + #size + '-sort-' + #sortBy"
    )
    @Override
    public List<Driver> findAll(String name, String lastName, DriverStatus status,
                                int page, int size, String sortBy) {

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));

        Specification<DriverJpaEntity> spec = Specification
                .where(DriverSpecification.hasName(name))
                .and(DriverSpecification.hasLastName(lastName))
                .and(DriverSpecification.hasStatus(status));

        return driverSpringDataRepository.findAll(spec, pageable)
                .getContent()
                .stream()
                .map(driverEntityMapper::mapToDriver)
                .toList();

    }

    @Caching(evict = {
            @CacheEvict(value = "drivers", key = "#id"),
            @CacheEvict(value = "drivers", key = "'all'")
    })
    @Override
    public void deleteById(Integer id) {
        driverSpringDataRepository.deleteById(id);
    }

    @Override
    public boolean existsByNumIdentification(Integer numIdentification) {
        return driverSpringDataRepository.existsByNumIdentification(numIdentification);
    }
}
