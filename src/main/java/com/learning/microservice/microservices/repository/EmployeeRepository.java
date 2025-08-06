package com.learning.microservice.microservices.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.learning.microservice.microservices.entity.Employee;

// @Repository
public interface EmployeeRepository  extends JpaRepository<Employee,Integer>{
    // JpaRepository provides all the necessary methods for CRUD operations
    // No additional methods are needed here unless specific queries are required
}
