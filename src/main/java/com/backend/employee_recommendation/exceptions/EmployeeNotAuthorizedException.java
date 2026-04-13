package com.backend.employee_recommendation.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;


@ResponseStatus(HttpStatus.FORBIDDEN)
public class EmployeeNotAuthorizedException extends RuntimeException{
    public EmployeeNotAuthorizedException(String msg) {
        super(msg);
    }
}
