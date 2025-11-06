package com.ems.main;

import com.ems.dao.DBConnection;
import com.ems.ui.LoginUI;
import com.ems.ui.ConsoleUI;

public class MainApp {
    public static void main(String[] args) {
        System.out.println("Starting Employee Management System...");
        
        // Test database connection first
        if (!DBConnection.testConnection()) {
            System.out.println("Cannot start application. Database connection failed!");
            System.out.println("Please check:");
            System.out.println("1. MySQL server is running");
            System.out.println("2. Database 'ems_db' exists");
            System.out.println("3. Credentials in DBConnection.java are correct");
            return;
        }
        
        LoginUI loginUI = new LoginUI();
        
        if (loginUI.showLogin()) {
            ConsoleUI consoleUI = new ConsoleUI();
            consoleUI.showMainMenu();
        }
    }
}