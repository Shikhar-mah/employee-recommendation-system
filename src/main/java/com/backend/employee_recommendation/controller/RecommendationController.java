package com.backend.employee_recommendation.controller;

import com.backend.employee_recommendation.dto.EmployeeScore;
import com.backend.employee_recommendation.dto.RecommendationResultDTO;
import com.backend.employee_recommendation.service.RecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/recommendation")
public class RecommendationController {

    @Autowired
    RecommendationService recommendationService;

    @GetMapping("/{projectId}")
    public ResponseEntity<List<RecommendationResultDTO>> getScoredEmployee(@PathVariable UUID projectId){
        return ResponseEntity.ok(recommendationService.recommendationAlgorithm(projectId));
    }
}
