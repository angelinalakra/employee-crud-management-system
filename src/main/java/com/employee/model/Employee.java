package com.employee.model;

public class Employee{

    private int employeeId;
    private String name;
    private String email;
    private String department;
    private String role;

    public Employee(int employeeId, String name,
                    String email, String department, String role) {
        this.employeeId = employeeId;
        this.name = name;
        this.email = email;
        this.department = department;
        this.role = role;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartment() {
        return department;
    }

    public String getRole() {
        return role;
    }
}

