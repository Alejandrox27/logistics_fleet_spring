package org.didiermej.logistic_fleet.routes.domain.port;

import org.didiermej.logistic_fleet.routes.domain.entity.Route;
import org.didiermej.logistic_fleet.routes.domain.enums.RouteStatus;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RouteRepository {
    Route update(Route route);
    List<Route> findAll(String origin, String destination, LocalDate travelDate, RouteStatus status,
                        LocalDate startDate, LocalDate endDate, int page, int size, String sortBy);
    Optional<Route> findById(Integer id);
    void deleteById (Integer id);

    void createRoute(
            String origin,
            String destination,
            Integer idVehicle,
            Integer idDriver,
            LocalDate travelDate,
            Double distance
    );

    void completeRoute(
            Integer idRoute,
            Double fuelConsumed,
            Double distance
    );
}
