package com.backend.employee_recommendation.module;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Table(
        name = "employee",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"empId", "email"}
                )
        }
)
@Data
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    Long id;

    @NotNull
    @Pattern(regexp = "^COM\\d{3}$", message = "The Employee Id is in incorrect format. Please refer this format Eg: COM001")
    String empId;

    @NotNull
    @Pattern(regexp = "^[A-Za-z ]+$", message = "The name must be alphabets only")
    @Size(min = 3, max = 20)
    String name;

    @NotNull
    @Email(message = "Please enter the correct email")
//    @Column(name = "email")
    String email;

    @NotNull
    String department;

    @NotNull
    @Pattern(regexp = "\\d{2}", message = "Experience has to be in only numbers")
    String experience;

    @NotNull
    String designation;

    @NotNull
    String skills;
}
