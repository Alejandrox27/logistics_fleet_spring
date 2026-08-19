package org.didiermej.logistic_fleet.common.exceptions;

import jakarta.servlet.http.HttpServletRequest;
import org.didiermej.logistic_fleet.drivers.domain.exception.DriverNotFoundException;
import org.didiermej.logistic_fleet.drivers.domain.exception.LicenseCategoryNotFoundException;
import org.didiermej.logistic_fleet.routes.domain.exception.RouteNotFoundException;
import org.didiermej.logistic_fleet.vehicles.domain.exception.VehicleNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class ApiExceptionHandler {

    // Jakarta validations (@Valid)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseBody
    public ErrorMessage badRequest (HttpServletRequest request, MethodArgumentNotValidException exception) {
        log.warn("Validation error on path [{}]: {}", request.getRequestURI(), exception.getMessage());
        Map<String, String> errors = new HashMap<>();
        exception.getBindingResult().getFieldErrors().forEach(error ->
                    errors.put(error.getField(), error.getDefaultMessage())
        );

        return new ErrorMessage(
                "Validation failed for one or more fields",
                exception.getClass().getSimpleName(),
                request.getRequestURI(),
                errors
        );
    }

    // Not Found exception (404)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    @ExceptionHandler({
            DriverNotFoundException.class,
            VehicleNotFoundException.class,
            RouteNotFoundException.class,
            LicenseCategoryNotFoundException.class
    })
    @ResponseBody
    public ErrorMessage handleNotFound(HttpServletRequest request, Exception exception) {
        log.warn("Resource not found on path [{}]: {}", request.getRequestURI(), exception.getMessage());
        return new ErrorMessage(
                exception.getMessage(),
                exception.getClass().getSimpleName(),
                request.getRequestURI()
        );
    }

    // Database exceptions and triggers postgreSQL (409)
    @ResponseStatus(HttpStatus.CONFLICT)
    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseBody
    public ErrorMessage handleDataIntegrityViolation (HttpServletRequest request, DataIntegrityViolationException exception) {
        String rootMessage = exception.getRootCause() != null ? exception.getRootCause().getMessage() : exception.getMessage();
        log.error("Database conflict on path [{}]: {}", request.getRequestURI(), rootMessage);

        return new ErrorMessage(
                "Database integrity violation: " + rootMessage,
                exception.getClass().getSimpleName(),
                request.getRequestURI()
        );
    }

    // Logic validations / enterprise rules (400)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseBody
    public ErrorMessage handleIllegalArgument (HttpServletRequest request, IllegalArgumentException exception) {
        log.warn("Illegal argument on path [{}]: {}", request.getRequestURI(), exception.getMessage());
        return new ErrorMessage(
                exception.getMessage(),
                exception.getClass().getSimpleName(),
                request.getRequestURI()
        );
    }

    // JSON malformed or invalid ENUMS (400)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseBody
    public ErrorMessage handleInvalidJson(HttpServletRequest request, HttpMessageNotReadableException exception) {
        log.warn("Malformed JSON or invalid enum on path [{}]: {}", request.getRequestURI(), exception.getMessage());
        return new ErrorMessage(
                "Malformed JSON request or invalid field format",
                exception.getClass().getSimpleName(),
                request.getRequestURI()
        );
    }

    // Internal server error / Unexpected errors (500)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    @ExceptionHandler(Exception.class)
    @ResponseBody
    public ErrorMessage handleGenericException(HttpServletRequest request, Exception exception) {
        log.error("Unexpected server error on path [{}]: ", request.getRequestURI(), exception);
        return new ErrorMessage(
                "An unexpected internal error occurred: " + exception.getMessage(),
                exception.getClass().getSimpleName(),
                request.getRequestURI()
        );
    }

}
