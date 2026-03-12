package com.backend.employee_recommendation.service;

import com.backend.employee_recommendation.dto.EmployeeDTO;
import com.backend.employee_recommendation.dto.EmployeeScore;
import com.backend.employee_recommendation.dto.RecommendationResultDTO;
import com.backend.employee_recommendation.model.Employee;

import java.util.List;
import java.util.SortedMap;
import java.util.UUID;

public interface RecommendationService {

    List<RecommendationResultDTO> recommendationAlgorithm(UUID projectId);
}
