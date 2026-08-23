package org.didiermej.logistic_fleet.routes.infrastructure.database.specification;

import org.didiermej.logistic_fleet.drivers.domain.enums.DriverStatus;
import org.didiermej.logistic_fleet.drivers.infrastructure.database.entity.DriverJpaEntity;
import org.didiermej.logistic_fleet.routes.domain.enums.RouteStatus;
import org.didiermej.logistic_fleet.routes.infrastructure.database.entity.RouteJpaEntity;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;

public class RouteSpecification {

    public static Specification<RouteJpaEntity> hasOrigin(String origin) {
        return (root, query, builder) ->
                origin == null ? null : builder.like(
                        builder.lower(root.get("origin")),
                        "%" + origin.toLowerCase() + "%"
                );
    }

    public static Specification<RouteJpaEntity> hasDestination(String destination) {
        return (root, query, builder) ->
                destination == null ? null : builder.like(
                        builder.lower(root.get("destination")),
                        "%" + destination.toLowerCase() + "%"
                );
    }

    public static Specification<RouteJpaEntity> hasStatus(RouteStatus status) {
        return (root, query, builder) ->
                status == null ? null : builder.equal(root.get("routeStatus"), status);
    }

    public static Specification<RouteJpaEntity> hasTravelDate(LocalDate travelDate) {
        return (root, query, builder) ->
                travelDate == null ? null : builder.equal(root.get("travelDate"), travelDate);
    }

    public static Specification<RouteJpaEntity> travelDateBetween(LocalDate startDate, LocalDate endDate) {
        return (root, query, builder) -> {
            if (startDate != null && endDate != null) {
                // travelDate BETWEEN startDate AND endDate
                return builder.between(root.get("travelDate"), startDate, endDate);
            } else if (startDate != null) {
                // travelDate >= startDate
                return builder.greaterThanOrEqualTo(root.get("travelDate"), startDate);
            } else if (endDate != null) {
                // travelDate <= endDate
                return builder.lessThanOrEqualTo(root.get("travelDate"), endDate);
            }
            return null;
        };
    }
}
