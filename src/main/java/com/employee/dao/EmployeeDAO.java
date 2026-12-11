


package com.employee.dao;

import com.employee.model.Employee;
import com.employee.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeDAO {

    // 1. Add Employee
    public boolean addEmployee(Employee employee) {

        String sql = "INSERT INTO employees "
                + "(name, email, department, role) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) return false;

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setString(1, employee.getName());
                statement.setString(2, employee.getEmail());
                statement.setString(3, employee.getDepartment());
                statement.setString(4, employee.getRole());

                return statement.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error adding employee: " + e.getMessage());
            return false;
        }
    }

    // 2. View All Employees
    public void viewAllEmployees() {

        String sql = "SELECT * FROM employees";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                System.out.println("Database connection failed!");
                return;
            }

            try (PreparedStatement statement =
                         connection.prepareStatement(sql);
                 ResultSet rs = statement.executeQuery()) {

                System.out.println("\n===== EMPLOYEE LIST =====");

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    System.out.println("Employee ID: "
                            + rs.getInt("employee_id"));
                    System.out.println("Name: "
                            + rs.getString("name"));
                    System.out.println("Email: "
                            + rs.getString("email"));
                    System.out.println("Department: "
                            + rs.getString("department"));
                    System.out.println("Role: "
                            + rs.getString("role"));

                    System.out.println("-------------------------");
                }

                if (!found) {
                    System.out.println("No employees found.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving employees: "
                    + e.getMessage());
        }
    }

    // 3. Update Employee
    public boolean updateEmployee(int employeeId,
                                  String department,
                                  String role) {

        String sql = "UPDATE employees SET department = ?, "
                + "role = ? WHERE employee_id = ?";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) return false;

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setString(1, department);
                statement.setString(2, role);
                statement.setInt(3, employeeId);

                return statement.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error updating employee: "
                    + e.getMessage());
            return false;
        }
    }

    // 4. Delete Employee
    public boolean deleteEmployee(int employeeId) {

        String sql = "DELETE FROM employees WHERE employee_id = ?";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) return false;

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setInt(1, employeeId);

                return statement.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error deleting employee: "
                    + e.getMessage());
            return false;
        }
    }
}
