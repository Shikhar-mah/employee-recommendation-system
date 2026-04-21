package com.backend.employee_recommendation.repository;

import com.backend.employee_recommendation.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, UUID> {

//    @Query("SELECT DISTINCT e FROM Employee e JOIN e.skills s WHERE s.name IN :skills")
//    List<Employee> findEmployeesBySkills(@Param("skills") List<String> skills);
    Optional<Employee> findByEmail(String email);

    // Eagerly fetch skills for caching and API responses
    @Query("SELECT e FROM Employee e LEFT JOIN FETCH e.skills WHERE e.email = :email")
    Optional<Employee> findByEmailWithSkills(@Param("email") String email);

    // Eagerly fetch all employees with skills
    @Query("SELECT DISTINCT e FROM Employee e LEFT JOIN FETCH e.skills")
    List<Employee> findAllWithSkills();

}
