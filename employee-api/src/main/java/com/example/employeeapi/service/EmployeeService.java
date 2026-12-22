package com.example.employeeapi.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.employeeapi.model.Employee;

@Service
public class EmployeeService {

    private final List<Employee> employees = new ArrayList<Employee>();

    public EmployeeService() {
        employees.add(new Employee(1, "Raju", "Java Developer", 45000));
        employees.add(new Employee(2, "Kiran", "Software Engineer", 50000));
        employees.add(new Employee(3, "Arun", "Spring Boot Developer", 55000));
    }

    public List<Employee> getAllEmployees() {
        return employees;
    }

    public Employee getEmployeeById(int id) {
        return employees.stream()
                .filter(employee -> employee.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public Employee addEmployee(Employee employee) {
        employees.add(employee);
        return employee;
    }

    public Employee updateEmployee(int id, Employee updatedEmployee) {
        Employee existingEmployee = getEmployeeById(id);

        if (existingEmployee == null) {
            return null;
        }

        existingEmployee.setName(updatedEmployee.getName());
        existingEmployee.setDesignation(updatedEmployee.getDesignation());
        existingEmployee.setSalary(updatedEmployee.getSalary());

        return existingEmployee;
    }

    public boolean deleteEmployee(int id) {
        return employees.removeIf(employee -> employee.getId() == id);
    }

    public List<Employee> getEmployeesByDesignation(String designation) {
        return employees.stream()
                .filter(employee -> employee.getDesignation() != null
                        && employee.getDesignation().equalsIgnoreCase(designation))
                .collect(Collectors.toList());
    }

    public List<Employee> getEmployeesWithSalaryGreaterThan(double salary) {
        return employees.stream()
                .filter(employee -> employee.getSalary() > salary)
                .collect(Collectors.toList());
    }

    public int getEmployeeCount() {
        return employees.size();
    }

    public Employee getHighestPaidEmployee() {
        return employees.stream()
                .max((first, second) -> Double.compare(first.getSalary(), second.getSalary()))
                .orElse(null);
    }
}
