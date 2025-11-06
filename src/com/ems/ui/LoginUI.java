package com.ems.ui;

import com.ems.dao.EmployeeDAO;
import java.util.Scanner;

public class LoginUI {
    private EmployeeDAO employeeDAO;
    private Scanner scanner;
    
    public LoginUI() {
        this.employeeDAO = new EmployeeDAO();
        this.scanner = new Scanner(System.in);
    }
    
    public boolean showLogin() {
        System.out.println("\n=== EMPLOYEE MANAGEMENT SYSTEM ===");
        System.out.println("Please login to continue");
        
        System.out.print("Username: ");
        String username = scanner.nextLine();
        
        System.out.print("Password: ");
        String password = scanner.nextLine();
        
        if (employeeDAO.validateAdmin(username, password)) {
            System.out.println("Login successful! Welcome, " + username);
            return true;
        } else {
            System.out.println("Invalid credentials! Access denied.");
            return false;
        }
    }
}