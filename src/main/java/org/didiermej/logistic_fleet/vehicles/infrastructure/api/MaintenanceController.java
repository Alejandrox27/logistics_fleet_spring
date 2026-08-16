package org.didiermej.logistic_fleet.vehicles.infrastructure.api;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Mediator;
import org.didiermej.logistic_fleet.vehicles.application.command.deleteMaintenance.DeleteMaintenanceRequest;
import org.didiermej.logistic_fleet.vehicles.application.command.finishMaintenance.FinishMaintenanceRequest;
import org.didiermej.logistic_fleet.vehicles.application.command.registerMaintenance.RegisterMaintenanceRequest;
import org.didiermej.logistic_fleet.vehicles.application.query.getMaintenancesFromVehicle.GetMaintenancesRequest;
import org.didiermej.logistic_fleet.vehicles.application.query.getMaintenancesFromVehicle.GetMaintenancesResponse;
import org.didiermej.logistic_fleet.vehicles.application.query.getMonthlyCosts.GetMonthlyCostsRequest;
import org.didiermej.logistic_fleet.vehicles.application.query.getMonthlyCosts.GetMonthlyCostsResponse;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.maintenances.request.RegisterMaintenanceDto;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.maintenances.response.MaintenanceDto;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.dto.maintenances.response.MonthlyMaintenanceCostDto;
import org.didiermej.logistic_fleet.vehicles.infrastructure.api.mapper.MaintenanceMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequiredArgsConstructor
@RestController
public class MaintenanceController implements MaintenanceApi {

    private final Mediator mediator;
    private final MaintenanceMapper mapper;

    @Override
    public ResponseEntity<List<MonthlyMaintenanceCostDto>> getMonthlyMaintenanceCost() {
        GetMonthlyCostsResponse monthlyCostsResponse = mediator.dispatch(new GetMonthlyCostsRequest());

        List<MonthlyMaintenanceCostDto> monthlyMaintenanceCostDtoList = monthlyCostsResponse.getMonthlyCosts()
                .stream()
                .map(mapper::mapToMonthlyMaintenanceCostDto)
                .toList();

        return ResponseEntity.ok(monthlyMaintenanceCostDtoList);
    }

    @Override
    public ResponseEntity<List<MaintenanceDto>> getMaintenancesByVehicleId(Integer vehicleId) {
        GetMaintenancesResponse response = mediator.dispatch(new GetMaintenancesRequest(vehicleId));

        List<MaintenanceDto> maintenanceDtoList = response.getMaintenances()
                .stream()
                .map(mapper::mapToMaintenanceDto)
                .toList();

        return ResponseEntity.ok(maintenanceDtoList);
    }

    @Override
    public ResponseEntity<Void> registerMaintenance(RegisterMaintenanceDto registerMaintenanceDto) {
        RegisterMaintenanceRequest registerMaintenanceRequest = mapper.mapToRegisterMaintenanceRequest(registerMaintenanceDto);

        mediator.dispatch(registerMaintenanceRequest);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @Override
    public ResponseEntity<Void> finishMaintenance(Integer vehicleId) {
        mediator.dispatch(new FinishMaintenanceRequest(vehicleId));

        return ResponseEntity.ok().build();
    }

    @Override
    public ResponseEntity<Void> deleteMaintenanceById(Integer id) {
        mediator.dispatchAsync(new DeleteMaintenanceRequest(id));

        return ResponseEntity.accepted().build();
    }
}