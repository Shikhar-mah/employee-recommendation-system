package com.backend.employee_recommendation.module;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Table(
        name = "project",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"email", "empId"}
                )
        }
)
@Data
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    int id;

    @NotNull
    @Pattern(regexp = "^PRO\\d$", message = "The Project Id is in incorrect format. Please refer this format Eg: PRO003")
    String projectId;

    @NotNull
    @Pattern(regexp = "^[A-Za-z]*$", message = "The name must be alphabets only")
    @Size(min = 3, max = 40)
    String vendorName;

    @NotNull
    @Email(message = "Please enter the correct email")
    String vendorEmail;

    @NotNull
    String skillsRequired;
}
