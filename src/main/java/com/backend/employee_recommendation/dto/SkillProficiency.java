package com.backend.employee_recommendation.dto;

import com.backend.employee_recommendation.model.ProficiencyLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SkillProficiency {
    private String skillName;
    private ProficiencyLevel proficiency;
}
