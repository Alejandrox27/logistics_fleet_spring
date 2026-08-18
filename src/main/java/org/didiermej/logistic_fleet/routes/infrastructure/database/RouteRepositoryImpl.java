package org.didiermej.logistic_fleet.routes.infrastructure.database;

import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.didiermej.logistic_fleet.routes.domain.entity.Route;
import org.didiermej.logistic_fleet.routes.domain.port.RouteRepository;
import org.didiermej.logistic_fleet.routes.infrastructure.database.entity.RouteJpaEntity;
import org.didiermej.logistic_fleet.routes.infrastructure.database.mapper.RouteEntityMapper;
import org.didiermej.logistic_fleet.routes.infrastructure.database.repository.RouteSpringDataRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class RouteRepositoryImpl implements RouteRepository {
    private final RouteSpringDataRepository routeSpringDataRepository;
    private final RouteEntityMapper routeEntityMapper;
    @Override
    public Route update(Route route) {
        RouteJpaEntity entity = routeEntityMapper.mapToRouteJpaEntity(route);
        RouteJpaEntity updated = routeSpringDataRepository.save(entity);
        return routeEntityMapper.mapToRoute(updated);
    }
    @Override
    @Transactional
    public List<Route> findAll() {
        return routeSpringDataRepository.findAll().stream()
                .map(routeEntityMapper::mapToRoute)
                .toList();
    }
    @Override
    @Transactional
    public Optional<Route> findById(Integer id) {
        return routeSpringDataRepository.findById(id)
                .map(routeEntityMapper::mapToRoute);
    }
    @Override
    public void deleteById(Integer id) {
        routeSpringDataRepository.deleteById(id);
    }

    @Override
    @Transactional
    public void createRoute(String origin, String destination, Integer idVehicle, Integer idDriver, LocalDate travelDate, Double distance) {
        routeSpringDataRepository.createRoute(origin, destination, idVehicle, idDriver, travelDate, distance);
    }
    @Override
    @Transactional
    public void completeRoute(Integer idRoute, Double fuelConsumed, Double distance) {
        routeSpringDataRepository.completeRoute(idRoute, fuelConsumed, distance);
    }
}
