package com.learning.microservice.microservices.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.learning.microservice.microservices.model.EmployeeCreateRequest;
import com.learning.microservice.microservices.model.EmployeeResponse;
import com.learning.microservice.microservices.service.EmployeeService;
import com.learning.microservice.microservices.service.Impl.EmployeeServiceImpl;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {


    private final EmployeeService employeeService;

     public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @PostMapping
    public EmployeeResponse create(@RequestBody @Valid EmployeeCreateRequest employeeRequest) {
        return employeeService.createEmployee(employeeRequest);
    }

    @GetMapping
    public List<EmployeeResponse> getEmployeeresponse(){

        return employeeService.listAll();
    }

    @GetMapping("{employeeNumber}")
    public EmployeeResponse getEmployeeByNumber(@PathVariable(value="employeeNumber") Integer employeeNumber) {
        return employeeService.getEmployeeByNumber(employeeNumber);
    }

    @DeleteMapping("{employeeNumber}")
    public ResponseEntity<String> deleteEmployee(@PathVariable(value="employeeNumber") Integer employeeNumber) {
        employeeService.deleteEmployee(employeeNumber);
       
        return ResponseEntity.ok("" + employeeNumber + " deleted successfully");
    }
}
