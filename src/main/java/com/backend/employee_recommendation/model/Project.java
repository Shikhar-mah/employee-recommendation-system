package com.backend.employee_recommendation.model;


import jakarta.persistence.*;
import lombok.Data;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "projects")
@Data
public class Project {

    @Id
    @GeneratedValue
    private UUID id;

    private String name;

    private String vendorName;

    @OneToMany(mappedBy = "project")
    private List<ProjectRequiredSkills> requiredSkills;
}
