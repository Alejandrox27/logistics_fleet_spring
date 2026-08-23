package org.didiermej.logistic_fleet.vehicles.infrastructure.database.specification;

import org.didiermej.logistic_fleet.vehicles.domain.enums.VehicleStatus;
import org.didiermej.logistic_fleet.vehicles.infrastructure.database.entity.VehicleJpaEntity;
import org.springframework.data.jpa.domain.Specification;

public class VehicleSpecification {

    public static Specification<VehicleJpaEntity> hasBrand(String brand) {
        return (root, query, builder) ->
                brand == null ? null : builder.like(
                        builder.lower(root.get("brand")),
                        "%" + brand.toLowerCase() + "%"
                );
    }

    public static Specification<VehicleJpaEntity> hasNumberPlate(String numberPlate) {
        return (root, query, builder) ->
                numberPlate == null ? null : builder.like(
                        builder.lower(root.get("numberPlate")),
                        "%" + numberPlate.toLowerCase() + "%"
                );
    }

    public static Specification<VehicleJpaEntity> hasModel (Short model) {
        return (root, query, builder) ->
                model == null ? null : builder.equal(root.get("model"), model);
    }

    public static Specification<VehicleJpaEntity> hasStatus(VehicleStatus status) {
        return (root, query, builder) ->
                status == null ? null : builder.equal(root.get("status"), status);
    }


}
