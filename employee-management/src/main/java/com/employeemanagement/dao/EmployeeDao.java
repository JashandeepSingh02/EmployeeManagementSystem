package com.employeemanagement.dao;

import com.employeemanagement.entity.Employee;
import java.util.List;

/**
 * Data Access Object (DAO) interface defining CRUD operations for Employee entities.
 */
public interface EmployeeDao {

    void saveEmployee(Employee employee);

    Employee getEmployeeById(Long id);

    List<Employee> getAllEmployees();

    void updateEmployee(Employee employee);

    void deleteEmployee(Long id);
}
