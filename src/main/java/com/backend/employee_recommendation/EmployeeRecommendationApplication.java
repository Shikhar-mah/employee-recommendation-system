package com.backend.employee_recommendation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class EmployeeRecommendationApplication {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeRecommendationApplication.class, args);
	}

}
