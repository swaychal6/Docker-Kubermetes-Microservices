package com.learning.microservice.microservices.service.Impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.learning.microservice.microservices.entity.Employee;
import com.learning.microservice.microservices.model.EmployeeCreateRequest;
import com.learning.microservice.microservices.model.EmployeeResponse;
import com.learning.microservice.microservices.repository.EmployeeRepository;
import com.learning.microservice.microservices.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {


    private final EmployeeRepository employeeRepository;

    private final ModelMapper modelMapper;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public EmployeeResponse createEmployee(EmployeeCreateRequest employeeRequest) {
        Employee employee = modelMapper.map(employeeRequest, Employee.class);
        employee = employeeRepository.save(employee);
        EmployeeResponse employeeResponse = modelMapper.map(employee, EmployeeResponse.class);
        return employeeResponse;
    }

    @Override
    public List<EmployeeResponse> listAll() {

        return employeeRepository.findAll().stream()
                .map(employee -> modelMapper.map(employee, EmployeeResponse.class))
                .toList();
    }

    @Override
    public EmployeeResponse getEmployeeByNumber(Integer employeeNumber) {
        Employee employee = employeeRepository.findById(employeeNumber)
                .orElseThrow(() -> new RuntimeException("Employee not found with number: " + employeeNumber));
        return modelMapper.map(employee, EmployeeResponse.class);
    }

    @Override
    public void deleteEmployee(Integer employeeNumber) {
        Employee employee = employeeRepository.findById(employeeNumber)
                .orElseThrow(() -> new RuntimeException("Employee not found with number: " + employeeNumber));
        employeeRepository.delete(employee);
    };


    

}
