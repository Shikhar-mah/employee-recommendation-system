package com.backend.employee_recommendation.exceptions;

import com.backend.employee_recommendation.exceptions.EmployeeNotAuthorizedException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmployeeNotAuthorizedException.class)
    public ResponseEntity<Map<String, Object>> handleUnauthorized(EmployeeNotAuthorizedException ex) {

        Map<String, Object> response = new HashMap<>();
        response.put("message", ex.getMessage());
        response.put("status", 401);

        return new ResponseEntity<>(response, HttpStatus.FORBIDDEN);
    }
}