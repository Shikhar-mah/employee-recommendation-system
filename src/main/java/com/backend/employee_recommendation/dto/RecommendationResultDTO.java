package com.backend.employee_recommendation.dto;

import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class RecommendationResultDTO {

    private String employeeId;
    private String employeeName;
    private int rank;
    private int score;
    private List<String> matchedSkills;
    private String explanation;

}
