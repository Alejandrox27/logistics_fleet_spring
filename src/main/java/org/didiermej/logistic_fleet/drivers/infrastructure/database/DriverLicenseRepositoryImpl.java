package org.didiermej.logistic_fleet.drivers.infrastructure.database;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.drivers.domain.entity.DriverLicense;
import org.didiermej.logistic_fleet.drivers.domain.port.DriverLicenseRepository;
import org.didiermej.logistic_fleet.drivers.infrastructure.database.entity.DriverLicenseJpaEntity;
import org.didiermej.logistic_fleet.drivers.infrastructure.database.mapper.DriverLicenseEntityMapper;
import org.didiermej.logistic_fleet.drivers.infrastructure.database.repository.DriverLicenseSpringDataRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class DriverLicenseRepositoryImpl implements DriverLicenseRepository {
    private final DriverLicenseSpringDataRepository driverLicenseSpringDataRepository;

    private final DriverLicenseEntityMapper driverLicenseEntityMapper;

    @CacheEvict(value = "drivers", allEntries = true)
    @Override
    public DriverLicense save(DriverLicense driverLicense) {
        DriverLicenseJpaEntity driverLicenseJpaEntity = driverLicenseEntityMapper.mapToDriverLicenseJpaEntity(driverLicense);

        DriverLicenseJpaEntity savedDriverLicense = driverLicenseSpringDataRepository.save(driverLicenseJpaEntity);

        return driverLicenseEntityMapper.mapToDriverLicense(savedDriverLicense);
    }

    @Override
    @Cacheable(value = "drivers", key = "'all'")
    public List<DriverLicense> findByDriverId(Integer driverId) {
        List<DriverLicenseJpaEntity> licenses = driverLicenseSpringDataRepository.findByDriverIdDriver(driverId);

        return licenses.stream()
                .map(driverLicenseEntityMapper::mapToDriverLicense)
                .toList();
    }
}
