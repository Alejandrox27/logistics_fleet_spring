package org.didiermej.logistic_fleet.vehicles.infrastructure.api;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Mediator;
import org.didiermej.logistic_fleet.vehicles.application.command.changeStatus.ChangeStatusVehicleRequest;
import org.didiermej.logistic_fleet.vehicles.application.command.changeStatus.ChangeStatusVehicleResponse;
import org.didiermej.logistic_fleet.vehicles.application.command.create.CreateVehicleRequest;
import org.didiermej.logistic_fleet.vehicles.application.command.create.CreateVehicleResponse;
import org.didiermej.logistic_fleet.vehicles.application.command.delete.DeleteVehicleRequest;
import org.didiermej.logistic_fleet.vehicles.application.command.update.UpdateVehicleRequest;
import org.didiermej.logistic_fleet.vehicles.application.command.update.UpdateVehicleResponse;
import org.didiermej.logistic_fleet.vehicles.application.query.getAll.GetAllVehiclesRequest;
import org.didiermej.logistic_fleet.vehicles.application.query.getAll.GetAllVehiclesResponse;
import org.didiermej.logistic_fleet.vehicles.application.query.getById.GetVehicleByIdRequest;
import org.didiermej.logistic_fleet.vehicles.application.query.getById.GetVehicleByIdResponse;
import org.didiermej.logistic_fleet.vehicles.application.query.getByPlate.GetVehicleByPlateRequest;
import org.didiermej.logistic_fleet.vehicles.application.query.getByPlate.GetVehicleByPlateResponse;
import org.didiermej.logistic_fleet.vehicles.domain.enums.VehicleStatus;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.vehicles.request.CreateVehicleDto;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.vehicles.request.UpdateVehicleDto;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.vehicles.response.VehicleDto;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.mapper.VehicleMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RequiredArgsConstructor
@RestController
public class VehicleController implements VehicleApi {
    private final Mediator mediator;
    private final VehicleMapper vehicleMapper;

    @Override
    public ResponseEntity<List<VehicleDto>> getAllVehicles(String brand, String numberPlate, Short model,
                                                           VehicleStatus status, int page, int size, String sortBy) {
        GetAllVehiclesResponse response = mediator.dispatch(new GetAllVehiclesRequest(
                brand,
                numberPlate,
                model,
                status,
                page,
                size,
                sortBy
        ));

        List<VehicleDto> vehicleDtoList = response.getVehicles()
                .stream()
                .map(vehicleMapper::mapToVehicleDto)
                .toList();

        return ResponseEntity.ok(vehicleDtoList);
    }

    @Override
    public ResponseEntity<VehicleDto> getVehicleById(Integer id) {
        GetVehicleByIdResponse response = mediator.dispatch(new GetVehicleByIdRequest(id));

        VehicleDto vehicleDto = vehicleMapper.mapToVehicleDto(response.getVehicle());

        return ResponseEntity.ok(vehicleDto);
    }

    @Override
    public ResponseEntity<VehicleDto> getVehicleByNumberPlate(String numberPlate) {
        GetVehicleByPlateResponse response = mediator.dispatch(new GetVehicleByPlateRequest(numberPlate));

        VehicleDto vehicleDto = vehicleMapper.mapToVehicleDto(response.getVehicle());

        return ResponseEntity.ok(vehicleDto);
    }

    @Override
    public ResponseEntity<VehicleDto> saveVehicle(CreateVehicleDto createVehicleDto) {
        CreateVehicleRequest createVehicleRequest = vehicleMapper.mapToCreateVehicleRequest(createVehicleDto);

        CreateVehicleResponse response = mediator.dispatch(createVehicleRequest);

        VehicleDto vehicleDto = vehicleMapper.mapToVehicleDto(response.getVehicle());

        URI location = URI.create("/api/v2/vehicles/" + vehicleDto.getIdVehicle());

        return ResponseEntity.created(location).body(vehicleDto);
    }

    @Override
    public ResponseEntity<VehicleDto> updateVehicle(UpdateVehicleDto updateVehicleDto) {
        UpdateVehicleRequest updateVehicleRequest = vehicleMapper.mapToUpdateVehicleRequest(updateVehicleDto);

        UpdateVehicleResponse updateVehicleResponse = mediator.dispatch(updateVehicleRequest);

        VehicleDto vehicleDto = vehicleMapper.mapToVehicleDto(updateVehicleResponse.getVehicle());

        return ResponseEntity.ok(vehicleDto);
    }

    @Override
    public ResponseEntity<VehicleDto> changeStatusVehicle(Integer id, VehicleStatus status) {
        ChangeStatusVehicleResponse changeStatusVehicleResponse = mediator.dispatch(ChangeStatusVehicleRequest.builder()
                .vehicleId(id)
                .vehicleStatus(status)
                .build()
        );

        VehicleDto vehicleDto = vehicleMapper.mapToVehicleDto(changeStatusVehicleResponse.getVehicle());

        return ResponseEntity.ok(vehicleDto);
    }

    @Override
    public ResponseEntity<Void> deleteVehicleById(Integer id) {
        mediator.dispatchAsync(new DeleteVehicleRequest(id));

        return ResponseEntity.accepted().build();
    }
}
