package com.backend.employee_recommendation.exceptions;

public class EmployeeNotAuthorizedException extends RuntimeException {
    public EmployeeNotAuthorizedException(String msg) {
        super(msg);
    }
}
