package com.backend.employee_recommendation.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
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

    @NotNull
    private String name;

    @Column(name = "vendor_name")
    private String vendorName;

    @Email
    @Column(unique = true)
    private String vendorEmail;

    @OneToMany(mappedBy = "project", fetch = FetchType.LAZY)
    private List<ProjectRequiredSkills> requiredSkills;
}
