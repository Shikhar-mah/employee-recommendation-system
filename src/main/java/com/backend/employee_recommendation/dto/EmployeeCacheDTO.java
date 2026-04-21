package com.backend.employee_recommendation.dto;

import com.backend.employee_recommendation.model.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeCacheDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private UUID id;
    private String empId;
    private String name;
    private String email;
    private String designation;
    private int experience;
    private boolean available;
    private Role role;
    private List<SkillProficiency> skills;
}