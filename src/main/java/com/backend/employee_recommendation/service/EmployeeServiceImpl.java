package com.backend.employee_recommendation.service;

import com.backend.employee_recommendation.dto.EmployeeCacheDTO;
import com.backend.employee_recommendation.dto.EmployeeDTO;
import com.backend.employee_recommendation.dto.SkillProficiency;
import com.backend.employee_recommendation.exceptions.EmployeeNotAuthorizedException;
import com.backend.employee_recommendation.exceptions.EmployeeNotFoundException;
import com.backend.employee_recommendation.model.Employee;
import com.backend.employee_recommendation.model.EmployeeSkill;
import com.backend.employee_recommendation.model.Role;
import com.backend.employee_recommendation.model.Skill;
import com.backend.employee_recommendation.repository.EmployeeRepository;
import com.backend.employee_recommendation.repository.EmployeeSkillRepository;
import com.backend.employee_recommendation.repository.SkillRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.nio.file.AccessDeniedException;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    EmployeeRepository employeeRepository;

    @Autowired
    SkillRepository skillRepository;

    @Autowired
    EmployeeSkillRepository employeeSkillRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

//    @Autowired
//    private JwtService jwtService;

    // Cache constants for consistency
    private static final String CACHE_EMPLOYEES = "employees";
    private static final String CACHE_PERSONAL_DETAILS = "employee";
    private static final String CACHE_EMPLOYEE_SKILLS = "employeeSkills";

    // -------------------------------------------------------------------------
    // Helper: Convert Employee entity to EmployeeCacheDTO
    // -------------------------------------------------------------------------
    private EmployeeCacheDTO toCacheDto(Employee employee) {
        EmployeeCacheDTO dto = new EmployeeCacheDTO();
        dto.setId(employee.getId());
        dto.setEmpId(employee.getEmpId());
        dto.setName(employee.getName());
        dto.setEmail(employee.getEmail());
        dto.setDesignation(employee.getDesignation());
        dto.setExperience(employee.getExperience());
        dto.setAvailable(employee.isAvailable());
        dto.setRole(employee.getRole());

        if (employee.getSkills() != null) {
            dto.setSkills(employee.getSkills().stream()
                    .map(es -> new SkillProficiency(
                            es.getSkill().getSkillName(),
                            es.getProficiency()))
                    .collect(Collectors.toList()));
        } else {
            dto.setSkills(new ArrayList<>());
        }
        return dto;
    }

    // -------------------------------------------------------------------------
    // CREATE
    // -------------------------------------------------------------------------
    @Override
    @Transactional
    @CacheEvict(value = CACHE_EMPLOYEES, allEntries = true)
    public Employee addEmployee(EmployeeDTO dto) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String roleStr = auth.getAuthorities().toString()
                .replace("[ROLE_", "").replace("]", "");
        Role role = Role.valueOf(roleStr);

        if (role.equals(Role.USER)) {
            throw new EmployeeNotAuthorizedException("You are not authorized to add an employee!");
        }

        Employee employee = new Employee();
        employee.setEmpId(dto.getEmpId());
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setPassword(passwordEncoder.encode(dto.getPassword()));
        employee.setDesignation(dto.getDesignation());
        employee.setExperience(dto.getExperience());
        employee.setAvailable(dto.isAvailable());
        employee.setRole(dto.getRole());

        List<EmployeeSkill> employeeSkills = new ArrayList<>();
        for (SkillProficiency sp : dto.getSkills()) {
            Skill skill = skillRepository.findBySkillName(sp.getSkillName())
                    .orElseGet(() -> skillRepository.save(new Skill(sp.getSkillName())));

            EmployeeSkill es = new EmployeeSkill();
            es.setEmployee(employee);
            es.setSkill(skill);
            es.setProficiency(sp.getProficiency());
            employeeSkills.add(es);
        }
        employee.setSkills(employeeSkills);
        return employeeRepository.save(employee);
    }

    //------------------------------------------------------------------------
    // READ ALL (cached a dto)
    //------------------------------------------------------------------------
    @Override
    @Transactional
    @Cacheable(value = CACHE_EMPLOYEES, key = "'all'")
    public List<EmployeeCacheDTO> fetchEmployeeList() {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String roleStr = auth.getAuthorities().toString()
                .replace("[ROLE_", "").replace("]", "");
        Role role = Role.valueOf(roleStr);

        if (role.equals(Role.USER)) {
            throw new EmployeeNotAuthorizedException("You are not authorized to access this section!");
        }

        List<Employee> employees = employeeRepository.findAllWithSkills();
        System.out.println("🔴The db has been hit.");
        employees.forEach(emp -> emp.getSkills().size()); // force initialization
        List<EmployeeCacheDTO> result = employees.stream()
                .map(this::toCacheDto)
                .collect(Collectors.toList());
        System.out.println("Fetched employees: " + result.size());
        return result;
    }

    // -------------------------------------------------------------------------
    // READ SINGLE FOR CACHE (used by other cached methods)
    // -------------------------------------------------------------------------
    @Override
    @Transactional
    @Cacheable(value = CACHE_EMPLOYEES, key = "#email")
    public EmployeeCacheDTO getEmployeeByEmailForCache(String email) {
        Employee employee = employeeRepository.findByEmailWithSkills(email)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with email: " + email));
        System.out.println("🔴DB has been hit!!");
        return toCacheDto(employee);
    }

    // -------------------------------------------------------------------------
    // UPDATE
    // (EMPLOYEE DETAILS)
    // -------------------------------------------------------------------------
    @Override
    @Transactional
    @CacheEvict(value = {CACHE_EMPLOYEES, CACHE_EMPLOYEE_SKILLS}, allEntries = true)
    public Employee updateEmployee(String email, EmployeeDTO dto) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String roleStr = auth.getAuthorities().toString()
                .replace("[ROLE_", "").replace("]", "");
        Role role = Role.valueOf(roleStr);

        if (role.equals(Role.USER)) {
            throw new EmployeeNotAuthorizedException("You are not authorized to update this entry!");
        }

        Employee employee = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Employee not found with email: " + email));

        if (Objects.nonNull(dto.getEmail()) && !dto.getEmail().isBlank()) {
            employee.setEmail(dto.getEmail());
        }
        if (Objects.nonNull(dto.getDesignation()) && !dto.getDesignation().isBlank()) {
            employee.setDesignation(dto.getDesignation());
        }
        if (dto.getExperience() > 0) {
            employee.setExperience(dto.getExperience());
        }
        employee.setAvailable(dto.isAvailable());
        if (Objects.nonNull(dto.getRole()) && role.equals(Role.ADMIN)) {
            employee.setRole(dto.getRole());
        }

        if (Objects.nonNull(dto.getSkills())) {
            Map<String, EmployeeSkill> existingSkillMap = employee.getSkills().stream()
                    .collect(Collectors.toMap(
                            es -> es.getSkill().getSkillName().toLowerCase(),
                            es -> es
                    ));
            List<EmployeeSkill> updatedSkills = new ArrayList<>();
            for (SkillProficiency sp : dto.getSkills()) {
                String key = sp.getSkillName().toLowerCase();
                Skill skill = skillRepository.findBySkillName(sp.getSkillName())
                        .orElseGet(() -> skillRepository.save(new Skill(sp.getSkillName())));

                EmployeeSkill existing = existingSkillMap.get(key);
                if (existing != null) {
                    existing.setProficiency(sp.getProficiency());
                    updatedSkills.add(existing);
                } else {
                    EmployeeSkill es = new EmployeeSkill();
                    es.setEmployee(employee);
                    es.setSkill(skill);
                    es.setProficiency(sp.getProficiency());
                    updatedSkills.add(es);
                }
            }
            employee.getSkills().clear();
            employee.getSkills().addAll(updatedSkills);
        }
        return employeeRepository.save(employee);
    }

    // -------------------------------------------------------------------------
    // DELETE
    // -------------------------------------------------------------------------
    @Override
    @CacheEvict(value = {CACHE_EMPLOYEES, CACHE_EMPLOYEE_SKILLS}, allEntries = true)
    public void deleteEmployee(UUID employeeId) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        Employee currentUser = employeeRepository.findByEmail(email)
                .orElseThrow(() -> new EmployeeNotFoundException("Current user not found"));
        Employee target = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new EmployeeNotFoundException("Target employee not found"));

        if (currentUser.getRole() == Role.USER && !currentUser.getId().equals(target.getId())) {
            throw new EmployeeNotAuthorizedException("Not allowed");
        }
        employeeRepository.deleteById(employeeId);
    }

    // -------------------------------------------------------------------------
    // FETCH MY DETAILS (not cached, uses DTO)
    // -------------------------------------------------------------------------
    @Override
    @Cacheable(value = CACHE_EMPLOYEES, key = "#email")
    public EmployeeCacheDTO fetchMyDetails(String email) {
        System.out.println("Entered the fetch detail function");

        Employee employee = employeeRepository.findByEmailWithSkills(email)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));

        System.out.println("🔴Error DB is hit");

        EmployeeCacheDTO myDetails = new EmployeeCacheDTO();

        myDetails = toCacheDto(employee);

        System.out.println("employee details fetched");

        return myDetails;
    }

    // -------------------------------------------------------------------------
    // FOR SPRING SECURITY (loads full entity, not cached)
    // -------------------------------------------------------------------------
    @Override
    @Transactional
    public Employee loadUserByEmail(String email) {
        return employeeRepository.findByEmailWithSkills(email)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
    }

    //****************** ADDITIONAL FUNCTION REQUIREMENTS ************//
    //FOR ABOVE OPERATIONS

    // Adding new skills to the old skills list
    private List<EmployeeSkill> updatedSkills(Employee employee, List<EmployeeSkill> newSkills, List<EmployeeSkill> oldSkills) {

        for(EmployeeSkill skill: newSkills){
            employeeSkillRepository.save(skill);
        }

        List<EmployeeSkill> updatedList = new ArrayList<>(oldSkills);
        updatedList.addAll(newSkills);

        return updatedList;
    }


    List<EmployeeSkill> getListOfEmployeeSkills(List<String> skills, Employee employee){

        //created a list of skills
        List<Skill> list_of_skills = new ArrayList<>();
        for(String skillName:skills){
            list_of_skills.add(new Skill(skillName));
        }

        //create a list of Employee Skills
        List<EmployeeSkill> list_of_emp_skills = new ArrayList<>();
        return null;
    }
}
