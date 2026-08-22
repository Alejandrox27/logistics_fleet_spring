package org.didiermej.logistic_fleet.drivers.domain.port;

import org.didiermej.logistic_fleet.drivers.domain.entity.Driver;

import java.util.List;
import java.util.Optional;

public interface DriverRepository {
    Driver save(Driver driver);
    Optional<Driver> findById(Integer id);
    List<Driver> findAll(int page, int size, String sortBy);
    void deleteById(Integer id);
    boolean existsByNumIdentification(Integer numIdentification);
}
