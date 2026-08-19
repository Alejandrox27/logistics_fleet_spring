package org.didiermej.logistic_fleet.drivers.infrastructure.database;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.drivers.domain.entity.LicenseCategory;
import org.didiermej.logistic_fleet.drivers.domain.port.LicenseCategoryRepository;
import org.didiermej.logistic_fleet.drivers.infrastructure.database.entity.LicenseCategoryJpaEntity;
import org.didiermej.logistic_fleet.drivers.infrastructure.database.mapper.LicenseCategoryEntityMapper;
import org.didiermej.logistic_fleet.drivers.infrastructure.database.repository.LicenseCategorySpringDataRepository;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class LicenseCategoryRepositoryImpl implements LicenseCategoryRepository {
    private final LicenseCategorySpringDataRepository licenseCategorySpringDataRepository;
    private final LicenseCategoryEntityMapper licenseCategoryEntityMapper;

    @Cacheable(value = "drivers", key = "'all'")
    @Override
    public List<LicenseCategory> findAll() {
        List<LicenseCategoryJpaEntity> categories = licenseCategorySpringDataRepository.findAll();

        return categories.stream()
                .map(licenseCategoryEntityMapper::mapToLicenseCategory)
                .toList();
    }

    @Cacheable(value = "drivers", key = "#id", unless = "#result == null || !#result.isPresent()")
    @Override
    public Optional<LicenseCategory> findById(Integer id) {
        Optional<LicenseCategoryJpaEntity> licenseCategoryJpaEntity = licenseCategorySpringDataRepository.findById(id);

        LicenseCategory licenseCategory = licenseCategoryEntityMapper.mapToLicenseCategory(licenseCategoryJpaEntity.orElse(null));

        return Optional.ofNullable(licenseCategory);
    }
}
