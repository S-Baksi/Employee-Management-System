package com.ems.ui;

import com.ems.service.EmployeeService;
import com.ems.service.SalaryService;
import com.ems.model.Employee;
import com.ems.model.Attendance;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private EmployeeService employeeService;
    private SalaryService salaryService;
    private Scanner scanner;
    
    public ConsoleUI() {
        this.employeeService = new EmployeeService();
        this.salaryService = new SalaryService();
        this.scanner = new Scanner(System.in);
    }
    
    public void showMainMenu() {
        while (true) {
            System.out.println("\n=== EMPLOYEE MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Mark Attendance");
            System.out.println("6. View Attendance");
            System.out.println("7. Salary Report");
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1 -> addEmployee();
                case 2 -> viewAllEmployees();
                case 3 -> updateEmployee();
                case 4 -> deleteEmployee();
                case 5 -> markAttendance();
                case 6 -> viewAttendance();
                case 7 -> salaryService.generateSalaryReport();
                case 8 -> {
                    System.out.println("Thank you for using EMS!");
                    return;
                }
                default -> System.out.println("Invalid option! Please try again.");
            }
        }
    }
    
    private void addEmployee() {
        System.out.println("\n--- Add New Employee ---");
        
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Error: Name cannot be empty!");
            return;
        }
        
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        
        System.out.print("Department: ");
        String department = scanner.nextLine().trim();
        if (department.isEmpty()) department = "General";
        
        System.out.print("Position: ");
        String position = scanner.nextLine().trim();
        if (position.isEmpty()) position = "Employee";
        
        System.out.print("Salary: ");
        double salary = getDoubleInput();
        if (salary < 0) {
            System.out.println("Error: Salary cannot be negative!");
            return;
        }
        
        if (employeeService.addEmployee(name, email, department, position, salary)) {
            System.out.println("Employee added successfully!");
        } else {
            System.out.println("Failed to add employee! Please check the inputs.");
        }
    }
    
    private void viewAllEmployees() {
        System.out.println("\n--- All Employees ---");
        List<Employee> employees = employeeService.getAllEmployees();
        
        if (employees.isEmpty()) {
            System.out.println("No employees found!");
        } else {
            employees.forEach(System.out::println);
        }
    }
    
    private void updateEmployee() {
        System.out.println("\n--- Update Employee ---");
        System.out.print("Enter Employee ID to update: ");
        int id = getIntInput();
        
        Employee employee = employeeService.getEmployeeById(id);
        if (employee == null) {
            System.out.println("Employee not found!");
            return;
        }
        
        System.out.println("Current details: " + employee);
        
        System.out.print("New Name (" + employee.getName() + "): ");
        String name = scanner.nextLine();
        if (name.isEmpty()) name = employee.getName();
        
        System.out.print("New Email (" + employee.getEmail() + "): ");
        String email = scanner.nextLine();
        if (email.isEmpty()) email = employee.getEmail();
        
        System.out.print("New Department (" + employee.getDepartment() + "): ");
        String department = scanner.nextLine();
        if (department.isEmpty()) department = employee.getDepartment();
        
        System.out.print("New Position (" + employee.getPosition() + "): ");
        String position = scanner.nextLine();
        if (position.isEmpty()) position = employee.getPosition();
        
        System.out.print("New Salary (" + employee.getSalary() + "): ");
        String salaryInput = scanner.nextLine();
        double salary = salaryInput.isEmpty() ? employee.getSalary() : Double.parseDouble(salaryInput);
        
        if (employeeService.updateEmployee(id, name, email, department, position, salary)) {
            System.out.println("Employee updated successfully!");
        } else {
            System.out.println("Failed to update employee!");
        }
    }
    
    private void deleteEmployee() {
        System.out.println("\n--- Delete Employee ---");
        System.out.print("Enter Employee ID to delete: ");
        int id = getIntInput();
        
        Employee employee = employeeService.getEmployeeById(id);
        if (employee == null) {
            System.out.println("Employee not found!");
            return;
        }
        
        System.out.println("Are you sure you want to delete: " + employee.getName() + "? (y/n)");
        String confirmation = scanner.nextLine();
        
        if (confirmation.equalsIgnoreCase("y")) {
            if (employeeService.deleteEmployee(id)) {
                System.out.println("Employee deleted successfully!");
            } else {
                System.out.println("Failed to delete employee!");
            }
        }
    }
    
    // FIXED: Only one markAttendance method (the improved version)
    private void markAttendance() {
        System.out.println("\n--- Mark Attendance ---");
        System.out.print("Enter Employee ID: ");
        int employeeId = getIntInput();
        
        Employee employee = employeeService.getEmployeeById(employeeId);
        if (employee == null) {
            System.out.println("Employee not found!");
            return;
        }
        
        System.out.println("Marking attendance for: " + employee.getName());
        
        LocalDate date;
        while (true) {
            System.out.print("Date (YYYY-MM-DD) [Today]: ");
            String dateInput = scanner.nextLine().trim();
            try {
                if (dateInput.isEmpty()) {
                    date = LocalDate.now();
                } else {
                    date = LocalDate.parse(dateInput);
                }
                break;
            } catch (Exception e) {
                System.out.println("Invalid date format! Please use YYYY-MM-DD");
            }
        }
        
        String status;
        while (true) {
            System.out.print("Status (PRESENT/ABSENT/LEAVE): ");
            status = scanner.nextLine().trim().toUpperCase();
            if (status.equals("PRESENT") || status.equals("ABSENT") || status.equals("LEAVE")) {
                break;
            }
            System.out.println("Invalid status! Please enter PRESENT, ABSENT, or LEAVE");
        }
        
        double hoursWorked = 0;
        if (status.equals("PRESENT")) {
            System.out.print("Hours Worked (0-24): ");
            hoursWorked = getDoubleInput();
            if (hoursWorked < 0 || hoursWorked > 24) {
                System.out.println("Invalid hours! Must be between 0-24");
                return;
            }
        }
        
        if (employeeService.markAttendance(employeeId, date, status, hoursWorked)) {
            System.out.println("Attendance marked successfully!");
        } else {
            System.out.println("Failed to mark attendance!");
        }
    }
    
    private void viewAttendance() {
        System.out.println("\n--- View Attendance ---");
        System.out.print("Enter Employee ID: ");
        int employeeId = getIntInput();
        
        Employee employee = employeeService.getEmployeeById(employeeId);
        if (employee == null) {
            System.out.println("Employee not found!");
            return;
        }
        
        System.out.println("Attendance for: " + employee.getName());
        List<Attendance> attendanceList = employeeService.getEmployeeAttendance(employeeId);
        
        if (attendanceList.isEmpty()) {
            System.out.println("No attendance records found!");
        } else {
            attendanceList.forEach(System.out::println);
        }
    }
    
    private int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input! Please enter a number: ");
            }
        }
    }
    
    private double getDoubleInput() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input! Please enter a number: ");
            }
        }
    }
}