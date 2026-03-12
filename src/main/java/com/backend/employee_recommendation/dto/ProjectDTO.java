package com.backend.employee_recommendation.dto;

import com.backend.employee_recommendation.model.Priority;
import com.backend.employee_recommendation.model.Project;
import com.backend.employee_recommendation.model.ProjectRequiredSkills;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Data
public class ProjectDTO {
    private String projectId;
    private String name;
    private String vendorName;
    private String email;
    private LocalDate startDate;
    private LocalDate endDate;
    private Priority priority;
    private List<RequiredSkillDTO> requiredSkills;
}
