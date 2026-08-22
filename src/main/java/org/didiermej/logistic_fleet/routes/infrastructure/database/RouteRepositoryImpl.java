package org.didiermej.logistic_fleet.routes.infrastructure.database;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.routes.domain.entity.Route;
import org.didiermej.logistic_fleet.routes.domain.port.RouteRepository;
import org.didiermej.logistic_fleet.routes.infrastructure.database.entity.RouteJpaEntity;
import org.didiermej.logistic_fleet.routes.infrastructure.database.mapper.RouteEntityMapper;
import org.didiermej.logistic_fleet.routes.infrastructure.database.repository.RouteSpringDataRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class RouteRepositoryImpl implements RouteRepository {
    private final RouteSpringDataRepository routeSpringDataRepository;
    private final RouteEntityMapper routeEntityMapper;

    @CacheEvict(value = "routes", allEntries = true)
    @Override
    public Route update(Route route) {
        RouteJpaEntity entity = routeEntityMapper.mapToRouteJpaEntity(route);
        RouteJpaEntity updated = routeSpringDataRepository.save(entity);
        return routeEntityMapper.mapToRoute(updated);
    }

    @Cacheable(value = "routes", key = "'page-' + #page + '-size-' + #size + '-sort-' + #sortBy")
    @Transactional(readOnly = true)
    @Override
    public List<Route> findAll(int page, int size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));

        return routeSpringDataRepository.findAll(pageable)
                .getContent()
                .stream()
                .map(routeEntityMapper::mapToRoute)
                .toList();
    }

    @Cacheable(value = "routes", key = "#id", unless = "#result == null || !#result.isPresent()")
    @Transactional(readOnly = true)
    @Override
    public Optional<Route> findById(Integer id) {
        return routeSpringDataRepository.findById(id)
                .map(routeEntityMapper::mapToRoute);
    }

    @CacheEvict(value = "routes", allEntries = true)
    @Override
    public void deleteById(Integer id) {
        routeSpringDataRepository.deleteById(id);
    }

    @CacheEvict(value = "routes", allEntries = true)
    @Transactional
    @Override
    public void createRoute(String origin, String destination, Integer idVehicle, Integer idDriver, LocalDate travelDate, Double distance) {
        routeSpringDataRepository.createRoute(origin, destination, idVehicle, idDriver, travelDate, distance);
    }

    @CacheEvict(value = "routes", allEntries = true)
    @Transactional
    @Override
    public void completeRoute(Integer idRoute, Double fuelConsumed, Double distance) {
        routeSpringDataRepository.completeRoute(idRoute, fuelConsumed, distance);
    }
}
