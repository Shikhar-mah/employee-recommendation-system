package com.backend.employee_recommendation.dto;

import com.backend.employee_recommendation.model.ProjectRequiredSkills;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class ProjectDTO {
    private UUID id;
    private String name;
    private String vendorName;
    private String email;
    private List<String> requiredSkills;
}
