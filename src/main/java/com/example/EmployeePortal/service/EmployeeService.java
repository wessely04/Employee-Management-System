package com.example.EmployeePortal.service;

import com.example.EmployeePortal.entity.Employee;
import com.example.EmployeePortal.jwt.JwtUtil;
import com.example.EmployeePortal.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public Employee addEmployee(Employee employee) {

        employee.setPassword(
                passwordEncoder.encode(employee.getPassword())
        );

        return employeeRepository.save(employee);
    }
    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }

    public String loginEmployee(String email, String password) {

        Employee employee = employeeRepository.findByEmail(email);

        if(employee == null) {
            return "User not found";
        }

        if(passwordEncoder.matches(password, employee.getPassword())) {
            return jwtUtil.generateToken(employee.getEmail());
        }

        return "Invalid Password";
    }
}
