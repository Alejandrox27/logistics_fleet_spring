package org.didiermej.logistic_fleet.vehicles.infrastructure.api.mapper;

import org.didiermej.logistic_fleet.vehicles.application.command.create.CreateVehicleRequest;
import org.didiermej.logistic_fleet.vehicles.application.command.update.UpdateVehicleRequest;
import org.didiermej.logistic_fleet.vehicles.domain.entity.Vehicle;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.vehicles.request.CreateVehicleDto;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.vehicles.request.UpdateVehicleDto;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.vehicles.response.VehicleDto;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING, unmappedTargetPolicy = ReportingPolicy.ERROR, unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface VehicleMapper {
    CreateVehicleRequest mapToCreateVehicleRequest (CreateVehicleDto createVehicleDto);

    UpdateVehicleRequest mapToUpdateVehicleRequest (UpdateVehicleDto updateVehicleDto);

    VehicleDto mapToVehicleDto (Vehicle vehicle);
}
