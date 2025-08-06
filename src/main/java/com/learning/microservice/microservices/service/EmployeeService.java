package com.learning.microservice.microservices.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.learning.microservice.microservices.model.EmployeeCreateRequest;
import com.learning.microservice.microservices.model.EmployeeResponse;

@Service
public interface EmployeeService {

    EmployeeResponse createEmployee(EmployeeCreateRequest employeeRequest);

    List<EmployeeResponse> listAll();

    EmployeeResponse getEmployeeByNumber(Integer employeeNumber);

    void deleteEmployee(Integer employeeNumber);

}
