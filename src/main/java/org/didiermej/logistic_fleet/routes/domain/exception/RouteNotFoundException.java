package org.didiermej.logistic_fleet.routes.domain.exception;

public class RouteNotFoundException extends RuntimeException {
    public RouteNotFoundException(Integer id) {
        super("The route with id " + id + " was not found");
    }
}
