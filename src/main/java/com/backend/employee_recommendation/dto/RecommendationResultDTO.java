package com.backend.employee_recommendation.dto;

import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class RecommendationResultDTO {

    private UUID employeeId;
    private String employeeName;
    private int rank;
    private int score;
    private List<String> matchedSkills;
    private String explanation;

//    void setExplanation(int skillCount, int experience, String designation){
//        this.explanation =
//                skillCount + " matching skills, " +
//                experience + " years experience, " +
//                designation;
//    }
}
