package com.backend.employee_recommendation.service;

import com.backend.employee_recommendation.dto.LoginSuccessfulDTO;
import com.backend.employee_recommendation.exceptions.EmployeeNotFoundException;
import com.backend.employee_recommendation.model.Employee;
import com.backend.employee_recommendation.repository.EmployeeRepository;
import lombok.extern.java.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.context.annotation.Bean;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthenticationService {

    @Autowired
    private JwtService jwtService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @CacheEvict(value = {"employees", "employee", "employeeSkills", "skills"}, allEntries = true)
    public LoginSuccessfulDTO authenticateUser(String username, String password) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username, password)
        );

        Employee emp =  employeeRepository.findByEmail(username)
                .orElseThrow(() -> new EmployeeNotFoundException("No employee was found with that email."));

        String token = jwtService.generateToken(emp);

        LoginSuccessfulDTO output_form = new LoginSuccessfulDTO();
        output_form.setToken(token);

        return output_form;

    }

    public void resetPassword(String email, String newPassword) {
        Employee employee = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new EmployeeNotFoundException("User not found"));

        employee.setPassword(passwordEncoder.encode(newPassword));
        employeeRepository.save(employee);
    }
}
