package com.learning.microservice.microservices.model;

import java.time.LocalDate;

import com.learning.microservice.microservices.entity.Gender;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EmployeeCreateRequest {

    @Past(message = "Birth date must be in the past")
    private LocalDate birthDate;

    @NotEmpty(message = "First name cannot be empty")
    private String firstName;

    @NotEmpty(message = "Last name cannot be empty")
    private String lastName;

    private Gender gender;

    @PastOrPresent(message = "hire_date must be in the past")
    private LocalDate hireDate;

}
