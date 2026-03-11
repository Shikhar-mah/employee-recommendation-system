package com.backend.employee_recommendation.dto;

import com.backend.employee_recommendation.model.ProjectRequiredSkills;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;

import java.util.List;
import java.util.UUID;

public class ProjectDTO {
    private UUID id;
    private String name;
    private String vendorName;
    private List<ProjectRequiredSkills> requiredSkills;
}
