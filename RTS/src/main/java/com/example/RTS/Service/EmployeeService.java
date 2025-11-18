package com.example.RTS.Service;

import com.example.RTS.Model.Employee;
import com.example.RTS.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    // Method to get all employees
    public List<Employee> getEmployees() {
        return repository.findAll();
    }

    // Method to get employee by ID
    public Employee getEmployeeById(Long id) {
        return repository.findById(id).orElse(null);  // Return null if not found
    }

    // Method to save a new employee
    public Employee saveEmployee(Employee employee) {
        return repository.save(employee);
    }

    // Method to delete an employee
    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }

    // Additional methods for updating, etc., can be added here
}

