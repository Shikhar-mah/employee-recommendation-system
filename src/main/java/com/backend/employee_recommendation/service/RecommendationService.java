package com.backend.employee_recommendation.service;

import com.backend.employee_recommendation.model.Employee;

import java.util.SortedMap;
import java.util.UUID;

public interface RecommendationService {

    void recommendationAlgorithm(UUID projectId);
    SortedMap<Integer, Employee> rankedEmployees();
}
