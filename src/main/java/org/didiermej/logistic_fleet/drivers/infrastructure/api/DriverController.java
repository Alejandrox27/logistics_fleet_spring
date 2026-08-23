package org.didiermej.logistic_fleet.drivers.infrastructure.api;

import lombok.RequiredArgsConstructor;
import org.didiermej.logistic_fleet.common.mediator.Mediator;
import org.didiermej.logistic_fleet.drivers.application.command.addLicense.AddLicenseRequest;
import org.didiermej.logistic_fleet.drivers.application.command.addLicense.AddLicenseResponse;
import org.didiermej.logistic_fleet.drivers.application.command.create.CreateDriverRequest;
import org.didiermej.logistic_fleet.drivers.application.command.create.CreateDriverResponse;
import org.didiermej.logistic_fleet.drivers.application.command.delete.DeleteDriverRequest;
import org.didiermej.logistic_fleet.drivers.application.command.update.UpdateDriverRequest;
import org.didiermej.logistic_fleet.drivers.application.command.update.UpdateDriverResponse;
import org.didiermej.logistic_fleet.drivers.application.command.updateStatus.UpdateStatusRequest;
import org.didiermej.logistic_fleet.drivers.application.command.updateStatus.UpdateStatusResponse;
import org.didiermej.logistic_fleet.drivers.application.query.getAll.GetAllDriversRequest;
import org.didiermej.logistic_fleet.drivers.application.query.getAll.GetAllDriversResponse;
import org.didiermej.logistic_fleet.drivers.application.query.getAllCategories.GetCategoriesRequest;
import org.didiermej.logistic_fleet.drivers.application.query.getAllCategories.GetCategoriesResponse;
import org.didiermej.logistic_fleet.drivers.application.query.getById.GetDriverByIdRequest;
import org.didiermej.logistic_fleet.drivers.application.query.getById.GetDriverByIdResponse;
import org.didiermej.logistic_fleet.drivers.application.query.getLicensesFromDriver.GetLicensesRequest;
import org.didiermej.logistic_fleet.drivers.application.query.getLicensesFromDriver.GetLicensesResponse;
import org.didiermej.logistic_fleet.drivers.domain.enums.DriverStatus;
import org.didiermej.logistic_fleet.drivers.infrastructure.api.dto.request.AddLicenseDto;
import org.didiermej.logistic_fleet.drivers.infrastructure.api.dto.request.CreateDriverDto;
import org.didiermej.logistic_fleet.drivers.infrastructure.api.dto.request.UpdateDriverDto;
import org.didiermej.logistic_fleet.drivers.infrastructure.api.dto.response.DriverDto;
import org.didiermej.logistic_fleet.drivers.infrastructure.api.dto.response.DriverLicenseDto;
import org.didiermej.logistic_fleet.drivers.infrastructure.api.dto.response.LicenseCategoryDto;
import org.didiermej.logistic_fleet.drivers.infrastructure.api.mapper.DriverMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RequiredArgsConstructor
@RestController
public class DriverController implements DriverApi {
    private final Mediator mediator;
    private final DriverMapper mapper;


    @Override
    public ResponseEntity<List<DriverDto>> getAllDrivers(String name, String lastName, DriverStatus status,
                                                         int page, int size, String sortBy) {

        GetAllDriversResponse response = mediator.dispatch(new GetAllDriversRequest(name, lastName, status, page, size, sortBy));

        List<DriverDto> driverDtoList = response.getDrivers().stream().map(mapper::mapToDriverDto).toList();

        return ResponseEntity.ok(driverDtoList);
    }

    @Override
    public ResponseEntity<List<LicenseCategoryDto>> getAllLicenseCategories() {
        GetCategoriesResponse response = mediator.dispatch(new GetCategoriesRequest());

        List<LicenseCategoryDto> licenseCategoryDtos = response
                .getCategories()
                .stream()
                .map(mapper::mapToLicenseCategoryDto)
                .toList();

        return ResponseEntity.ok(licenseCategoryDtos);
    }

    @Override
    public ResponseEntity<DriverDto> getDriverById(Integer id) {
        GetDriverByIdResponse driver = mediator.dispatch(new GetDriverByIdRequest(id));

        DriverDto driverDto = mapper.mapToDriverDto(driver.getDriver());

        return ResponseEntity.ok(driverDto);
    }

    @Override
    public ResponseEntity<List<DriverLicenseDto>> getDriverLicenses(Integer id) {
        GetLicensesResponse licensesResponse = mediator.dispatch(new GetLicensesRequest(id));

        List<DriverLicenseDto> licenseDtoList = licensesResponse.getLicenses()
                .stream()
                .map(mapper::mapToDriverLicenseDto)
                .toList();

        return ResponseEntity.ok(licenseDtoList);
    }

    @Override
    public ResponseEntity<DriverDto> saveDriver(CreateDriverDto createDriverDto) {
        CreateDriverRequest request = mapper.mapToCreateDriverRequest(createDriverDto);

        CreateDriverResponse response = mediator.dispatch(request);

        DriverDto driverDto = mapper.mapToDriverDto(response.getDriver());

        URI location = URI.create("/api/v2/drivers/" + driverDto.getIdDriver());

        return ResponseEntity.created(location).body(driverDto);
    }

    @Override
    public ResponseEntity<DriverDto> updateDriver(UpdateDriverDto updateDriverDto) {
        UpdateDriverRequest request = mapper.mapToUpdateDriverRequest(updateDriverDto);

        UpdateDriverResponse response = mediator.dispatch(request);

        DriverDto driverDto = mapper.mapToDriverDto(response.getDriver());

        return ResponseEntity.ok(driverDto);
    }

    @Override
    public ResponseEntity<Void> deleteDriverById(Integer id) {
        mediator.dispatchAsync(new DeleteDriverRequest(id));

        return ResponseEntity.accepted().build();
    }

    @Override
    public ResponseEntity<DriverLicenseDto> addLicenseToDriver(AddLicenseDto addLicenseDto) {
        AddLicenseRequest addLicenseRequest = mapper.mapToAddLicenseRequest(addLicenseDto);

        AddLicenseResponse response = mediator.dispatch(addLicenseRequest);

        DriverLicenseDto driverLicenseDto = mapper.mapToDriverLicenseDto(response.getDriverLicense());

        return ResponseEntity.ok(driverLicenseDto);
    }

    @Override
    public ResponseEntity<DriverDto> updateStatusDriver(Integer id, DriverStatus driverStatus) {
        UpdateStatusRequest request =UpdateStatusRequest.builder()
                .driverId(id)
                .driverStatus(driverStatus)
                .build();

        UpdateStatusResponse response = mediator.dispatch(request);

        DriverDto driverDto = mapper.mapToDriverDto(response.getDriver());

        return ResponseEntity.ok(driverDto);
    }
}
