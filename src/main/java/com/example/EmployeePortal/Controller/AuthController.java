package com.example.EmployeePortal.Controller;

import com.example.EmployeePortal.entity.Employee;
import com.example.EmployeePortal.service.EmployeeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/register")
    public Employee registerEmployee(@RequestBody Employee employee) {

        return employeeService.addEmployee(employee);
    }

    @PostMapping("/login")
    public String loginEmployee(@RequestBody Employee employee) {

        return employeeService.loginEmployee(
                employee.getEmail(),
                employee.getPassword()
        );
    }
}