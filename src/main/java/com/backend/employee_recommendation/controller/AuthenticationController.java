package com.backend.employee_recommendation.controller;

import com.backend.employee_recommendation.dto.LoginRequest;
import com.backend.employee_recommendation.dto.LoginSuccessfulDTO;
import com.backend.employee_recommendation.model.Employee;
import com.backend.employee_recommendation.service.AuthenticationService;
import com.backend.employee_recommendation.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;


@RestController
public class AuthenticationController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private AuthenticationService authenticationService;

    @PostMapping("/auth/login")
    public ResponseEntity<LoginSuccessfulDTO> login(@RequestBody LoginRequest request){
        System.out.println("🎉Login attempt");
        return ResponseEntity.ok(
                authenticationService.authenticateUser(
                        request.getEmail(), request.getPassword()
                )
        );
    }

    @PostMapping("/auth/reset-password")
    public ResponseEntity<String> resetPassword(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        String newPassword = request.get("password");

        authenticationService.resetPassword(email, newPassword);

        return ResponseEntity.ok("Password updated successfully");
    }
}
