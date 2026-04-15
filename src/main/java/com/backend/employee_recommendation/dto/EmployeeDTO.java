package com.backend.employee_recommendation.dto;

import com.backend.employee_recommendation.model.EmployeeSkill;
import com.backend.employee_recommendation.model.Role;
import com.backend.employee_recommendation.repository.EmployeeSkillRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
public class EmployeeDTO {
    private String empId;
    private String name;
    private String email;
    private String password;
    private String designation;
    private int experience;
    private boolean available;
    private Role role;
    private List<SkillProficiency> skills;

}
