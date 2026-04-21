package com.backend.employee_recommendation.dto;

import com.backend.employee_recommendation.model.ProficiencyLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SkillProficiency implements Serializable {
    private static final long serialVersionUID = 1L;

    private String skillName;
    private ProficiencyLevel proficiency;
}
