package com.example.employeeapi.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.employeeapi.model.Employee;
import com.example.employeeapi.service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable int id) {
        Employee employee = employeeService.getEmployeeById(id);
        return employee == null
                ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(employee);
    }

    @PostMapping
    public ResponseEntity<Employee> addEmployee(@RequestBody Employee employee) {
        if (employeeService.getEmployeeById(employee.getId()) != null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        Employee createdEmployee = employeeService.addEmployee(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdEmployee);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(
            @PathVariable int id,
            @RequestBody Employee employee) {
        Employee updatedEmployee = employeeService.updateEmployee(id, employee);
        return updatedEmployee == null
                ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(updatedEmployee);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable int id) {
        boolean deleted = employeeService.deleteEmployee(id);
        return deleted
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<Employee>> searchByDesignation(
            @RequestParam String designation) {
        return ResponseEntity.ok(
                employeeService.getEmployeesByDesignation(designation));
    }

    @GetMapping("/salary")
    public ResponseEntity<List<Employee>> getEmployeesByMinimumSalary(
            @RequestParam double greaterThan) {
        return ResponseEntity.ok(
                employeeService.getEmployeesWithSalaryGreaterThan(greaterThan));
    }

    @GetMapping("/count")
    public ResponseEntity<Integer> getEmployeeCount() {
        return ResponseEntity.ok(employeeService.getEmployeeCount());
    }

    @GetMapping("/highest-paid")
    public ResponseEntity<Employee> getHighestPaidEmployee() {
        Employee employee = employeeService.getHighestPaidEmployee();
        return employee == null
                ? ResponseEntity.notFound().build()
                : ResponseEntity.ok(employee);
    }
    @GetMapping("/welcome")
    public ResponseEntity<String> welcome() {
        return ResponseEntity.ok("Welcome! CI/CD automated deployment is working.");
    }
}
