package org.didiermej.logistic_fleet.drivers.infrastructure.database.specification;

import org.didiermej.logistic_fleet.drivers.domain.enums.DriverStatus;
import org.didiermej.logistic_fleet.drivers.infrastructure.database.entity.DriverJpaEntity;
import org.springframework.data.jpa.domain.Specification;

public class DriverSpecification {

    //FILTER: name contains the text
    public static Specification<DriverJpaEntity> hasName(String name) {
        return (root, query, builder) ->
                name == null ? null : builder.like(
                        builder.lower(root.get("name")),
                        "%" + name.toLowerCase() + "%"
                );
    }

    // FILTER: lastname contains the text
    public static Specification<DriverJpaEntity> hasLastName(String lastName) {
        return (root, query, builder) ->
                lastName == null ? null : builder.like(
                        builder.lower(root.get("lastName")),
                        "%" + lastName.toLowerCase() + "%"
                );
    }

    public static Specification<DriverJpaEntity> hasStatus(DriverStatus status) {
        return (root, query, builder ) ->
                                     status == null ? null : builder.equal(root.get("driverStatus"), status);
    }
}
