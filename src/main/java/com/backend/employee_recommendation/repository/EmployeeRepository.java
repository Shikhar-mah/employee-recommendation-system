package com.backend.employee_recommendation.repository;

import com.backend.employee_recommendation.module.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Query("SELECT DISTINCT e FROM Employee e JOIN e.skills s WHERE s.name IN :skills")
    List<Employee> findEmployeesBySkills(@Param("skills") List<String> skills);
}
