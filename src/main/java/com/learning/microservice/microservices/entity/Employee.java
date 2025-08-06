
package com.learning.microservice.microservices.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Past;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="tbl_employee")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "emp_no")
    private Integer employeeNumber;

    @Column(name="birth_date")
    @Past(message =  "Birth date must be in the past")
    private LocalDate birthDate;

    @Column(name="first_name")
    @NotEmpty(message = "First name cannot be empty")
    private String firstName;

    @Column(name="last_name")
    @NotEmpty(message = "Last name cannot be empty")
    private String lastName;

    // @Column(name = "")
    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Column(name="hire_date")
    @Past(message =  "hire_date must be in the past")
    private LocalDate hireDate;


}
