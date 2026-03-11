package com.backend.employee_recommendation.dto;

import com.backend.employee_recommendation.model.Employee;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmployeeScore {
    private Employee employee;
    private int score;

}
