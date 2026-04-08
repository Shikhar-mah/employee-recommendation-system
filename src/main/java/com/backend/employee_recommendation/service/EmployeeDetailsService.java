//package com.backend.employee_recommendation.service;
//
//import com.backend.employee_recommendation.repository.EmployeeRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Service;
//
//@Service
//public class EmployeeDetailsService implements UserDetailsService {
//
//    @Autowired
//    private EmployeeRepository employeeRepository;
//
//    @Override
//    public UserDetails loadUserByUsername(String email){
//        return employeeRepository.findByEmail(email)
//                .orElseThrow(() -> new UsernameNotFoundException("No Employee Found"));
//    }
//
//}
