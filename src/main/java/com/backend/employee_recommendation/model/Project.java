package com.backend.employee_recommendation.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "projects")
@Data
public class Project {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "proj_id", unique = true)
    private String projectId;

    @NotNull
    private String name;

    @Column(name = "vendor_name")
    private String vendorName;

    @Email
    private String vendorEmail;

    private LocalDate startDate;
    private LocalDate endDate;

    private Priority priority;

    @OneToMany(mappedBy = "project", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<ProjectRequiredSkills> requiredSkills;
}
