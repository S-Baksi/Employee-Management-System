package com.ems.service;

import com.ems.dao.EmployeeDAO;
import com.ems.model.Employee;
import java.util.List;

public class SalaryService {
    private EmployeeDAO employeeDAO;
    
    public SalaryService() {
        this.employeeDAO = new EmployeeDAO();
    }
    
    public double calculateTotalSalaryExpense() {
        List<Employee> employees = employeeDAO.getAllEmployees();
        return employees.stream()
                       .mapToDouble(Employee::getSalary)
                       .sum();
    }
    
    public double calculateDepartmentSalary(String department) {
        List<Employee> employees = employeeDAO.getAllEmployees();
        return employees.stream()
                       .filter(emp -> emp.getDepartment().equalsIgnoreCase(department))
                       .mapToDouble(Employee::getSalary)
                       .sum();
    }
    
    public void generateSalaryReport() {
        List<Employee> employees = employeeDAO.getAllEmployees();
        double totalExpense = calculateTotalSalaryExpense();
        
        System.out.println("\n=== SALARY REPORT ===");
        System.out.println("Total Employees: " + employees.size());
        System.out.println("Total Monthly Salary Expense: $" + String.format("%,.2f", totalExpense));
        System.out.println("Total Annual Salary Expense: $" + String.format("%,.2f", totalExpense * 12));
        
        System.out.println("\nDepartment-wise Breakdown:");
        employees.stream()
                .collect(java.util.stream.Collectors.groupingBy(Employee::getDepartment, 
                         java.util.stream.Collectors.summingDouble(Employee::getSalary)))
                .forEach((dept, total) -> 
                    System.out.printf("%-15s: $%,.2f%n", dept, total));
    }
}