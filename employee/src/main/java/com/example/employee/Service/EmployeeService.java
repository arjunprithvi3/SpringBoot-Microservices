package com.example.employee.Service;

import com.example.employee.DTO.APIResponseDto;
import com.example.employee.Model.Employee;

import java.util.List;

public interface EmployeeService {

    Employee createEmployee(Employee employee);

    APIResponseDto getEmployeeById(Long id);

    List<Employee> getAllEmployees();

    APIResponseDto updateEmployee(Long id, Employee employee);

    void deleteEmployee(Long id);
}