package com.ems.service;

import com.ems.dao.EmployeeDAO;
import com.ems.model.Employee;
import com.ems.model.Attendance;

import java.time.LocalDate;
import java.util.List;

public class EmployeeService {
    private EmployeeDAO employeeDAO;
    
    public EmployeeService() {
        this.employeeDAO = new EmployeeDAO();
    }
    
    public boolean addEmployee(String name, String email, String department, String position, double salary) {
        Employee employee = new Employee(0, name, email, department, position, salary, LocalDate.now());
        return employeeDAO.addEmployee(employee);
    }
    
    public List<Employee> getAllEmployees() {
        return employeeDAO.getAllEmployees();
    }
    
    public Employee getEmployeeById(int id) {
        return employeeDAO.getEmployeeById(id);
    }
    
    public boolean updateEmployee(int id, String name, String email, String department, String position, double salary) {
        Employee employee = employeeDAO.getEmployeeById(id);
        if (employee != null) {
            employee.setName(name);
            employee.setEmail(email);
            employee.setDepartment(department);
            employee.setPosition(position);
            employee.setSalary(salary);
            return employeeDAO.updateEmployee(employee);
        }
        return false;
    }
    
    public boolean deleteEmployee(int id) {
        return employeeDAO.deleteEmployee(id);
    }
    
    public boolean markAttendance(int employeeId, LocalDate date, String status, double hoursWorked) {
        Attendance attendance = new Attendance(0, employeeId, date, status, hoursWorked);
        return employeeDAO.markAttendance(attendance);
    }
    
    public List<Attendance> getEmployeeAttendance(int employeeId) {
        return employeeDAO.getAttendanceByEmployee(employeeId);
    }
}