package com.example.crud_employee.service;

import com.example.crud_employee.model.Employee;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    public List<Employee> getEmployees() {

        return List.of(
                new Employee(1L, "Dinesh", "dinesh@gmail.com"),
                new Employee(2L, "Arun", "arun@gmail.com")
        );
    }
}

