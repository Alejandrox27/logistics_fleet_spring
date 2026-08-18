package org.didiermej.logistic_fleet.routes.infrastructure.api;

import jakarta.validation.Valid;
import org.didiermej.logistic_fleet.routes.infrastructure.api.dto.request.CompleteRouteDto;
import org.didiermej.logistic_fleet.routes.infrastructure.api.dto.request.CreateRouteDto;
import org.didiermej.logistic_fleet.routes.infrastructure.api.dto.request.UpdateRouteDto;
import org.didiermej.logistic_fleet.routes.infrastructure.api.dto.response.RouteDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/v2/routes")
public interface RouteApi {
    @GetMapping
    ResponseEntity<List<RouteDto>> getAllRoutes();

    @GetMapping("/{id}")
    ResponseEntity<RouteDto> getRouteById(@PathVariable("id") Integer id);

    @PostMapping
    ResponseEntity<Void> createRoute (@RequestBody @Valid CreateRouteDto createRouteDto);

    @PutMapping
    ResponseEntity<RouteDto> updateRoute (@RequestBody @Valid UpdateRouteDto updateRouteDto);

    @PatchMapping("/finish")
    ResponseEntity<Void> completeRoute (@RequestBody @Valid CompleteRouteDto completeRouteDto);

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteRoute (@PathVariable("id") Integer id);

}
