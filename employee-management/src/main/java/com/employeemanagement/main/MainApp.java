package com.employeemanagement.main;

import com.employeemanagement.entity.Employee;
import com.employeemanagement.service.EmployeeService;
import com.employeemanagement.service.EmployeeServiceImpl;
import com.employeemanagement.util.HibernateUtil;
import java.util.List;

/**
 * Main application runner testing Hibernate CRUD operations.
 */
public class MainApp {

    public static void main(String[] args) {
        EmployeeService employeeService = new EmployeeServiceImpl();

        System.out.println("====== 1. Adding New Employees ======");
        Employee emp1 = new Employee("John Doe", "Software Engineering", 85000.00, "john.doe@example.com");
        Employee emp2 = new Employee("Jane Smith", "Data Analytics", 92000.00, "jane.smith@example.com");
        Employee emp3 = new Employee("Alex Johnson", "Human Resources", 65000.00, "alex.johnson@example.com");

        employeeService.addEmployee(emp1);
        employeeService.addEmployee(emp2);
        employeeService.addEmployee(emp3);
        System.out.println("Employees inserted successfully.");

        System.out.println("\n====== 2. Fetching All Employees ======");
        List<Employee> employeeList = employeeService.fetchAllEmployees();
        if (employeeList != null) {
            employeeList.forEach(System.out::println);
        }

        System.out.println("\n====== 3. Fetching Employee by ID (ID: 1) ======");
        Employee fetchedEmp = employeeService.fetchEmployeeById(1L);
        System.out.println("Fetched Employee: " + fetchedEmp);

        System.out.println("\n====== 4. Updating Employee Salary ======");
        if (fetchedEmp != null) {
            fetchedEmp.setSalary(95000.00);
            employeeService.modifyEmployee(fetchedEmp);
            System.out.println("Updated Employee: " + employeeService.fetchEmployeeById(1L));
        }

        System.out.println("\n====== 5. Deleting Employee (ID: 3) ======");
        employeeService.removeEmployee(3L);
        System.out.println("Employee deleted. Remaining employees list:");
        List<Employee> remainingEmployees = employeeService.fetchAllEmployees();
        if (remainingEmployees != null) {
            remainingEmployees.forEach(System.out::println);
        }

        // Gracefully shut down Hibernate SessionFactory
        HibernateUtil.shutdown();
        System.out.println("\n====== Application Execution Completed ======");
    }
}
