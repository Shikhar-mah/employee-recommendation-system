package com.backend.employee_recommendation.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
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

//    @Column(name = "emp_id", unique = true)
//    @NotNull
//    private String empId;

    @NotNull
    private String name;

    @NotNull
    @Email
    private String email;

    private String designation;

    private int experience;

    @OneToMany(mappedBy = "employee", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EmployeeSkill> skills;
}
