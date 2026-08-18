package org.didiermej.logistic_fleet.drivers.domain.exception;

public class LicenseCategoryNotFoundException extends RuntimeException {
    public LicenseCategoryNotFoundException(Integer categoryId) {
        super("The category with id "+ categoryId + " doesn't exists");
    }
}
