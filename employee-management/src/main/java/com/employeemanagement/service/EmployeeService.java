package com.employeemanagement.service;

import com.employeemanagement.entity.Employee;
import java.util.List;

/**
 * Service interface defining business operations for Employee entity.
 */
public interface EmployeeService {

    void addEmployee(Employee employee);

    Employee fetchEmployeeById(Long id);

    List<Employee> fetchAllEmployees();

    void modifyEmployee(Employee employee);

    void removeEmployee(Long id);
}
