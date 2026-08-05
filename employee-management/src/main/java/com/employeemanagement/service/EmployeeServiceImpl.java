package com.employeemanagement.service;

import com.employeemanagement.dao.EmployeeDao;
import com.employeemanagement.dao.EmployeeDaoImpl;
import com.employeemanagement.entity.Employee;
import java.util.List;

/**
 * Service implementation delegating operations to EmployeeDao.
 */
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeDao employeeDao;

    public EmployeeServiceImpl() {
        this.employeeDao = new EmployeeDaoImpl();
    }

    @Override
    public void addEmployee(Employee employee) {
        employeeDao.saveEmployee(employee);
    }

    @Override
    public Employee fetchEmployeeById(Long id) {
        return employeeDao.getEmployeeById(id);
    }

    @Override
    public List<Employee> fetchAllEmployees() {
        return employeeDao.getAllEmployees();
    }

    @Override
    public void modifyEmployee(Employee employee) {
        employeeDao.updateEmployee(employee);
    }

    @Override
    public void removeEmployee(Long id) {
        employeeDao.deleteEmployee(id);
    }
}
