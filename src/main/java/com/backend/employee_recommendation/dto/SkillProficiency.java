package com.backend.employee_recommendation.dto;

import com.backend.employee_recommendation.model.ProficiencyLevel;
import lombok.Data;

@Data
public class SkillProficiency {
    private String skillName;
    private ProficiencyLevel proficiency;
}
