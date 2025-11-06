package com.ems.model;

import java.time.LocalDate;

public class Attendance {
    private int id;
    private int employeeId;
    private LocalDate date;
    private String status; // PRESENT, ABSENT, LEAVE
    private double hoursWorked;

    public Attendance() {}

    public Attendance(int id, int employeeId, LocalDate date, String status, double hoursWorked) {
        this.id = id;
        this.employeeId = employeeId;
        this.date = date;
        this.status = status;
        this.hoursWorked = hoursWorked;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getEmployeeId() { return employeeId; }
    public void setEmployeeId(int employeeId) { this.employeeId = employeeId; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getHoursWorked() { return hoursWorked; }
    public void setHoursWorked(double hoursWorked) { this.hoursWorked = hoursWorked; }

    @Override
    public String toString() {
        return String.format("Attendance ID: %d | Employee ID: %d | Date: %s | Status: %s | Hours: %.1f", 
                            id, employeeId, date, status, hoursWorked);
    }
}