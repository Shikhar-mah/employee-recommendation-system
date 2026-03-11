package com.backend.employee_recommendation.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "employees")
@Data
public class Employee {

    @Id
    @GeneratedValue
    private UUID id;

    private String empId;

    private String name;

    private String email;

    private String designation;

    private int experience;

    @OneToMany(mappedBy = "employee")
    private List<EmployeeSkill> skills;
}
