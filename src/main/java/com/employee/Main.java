

package com.employee;

import com.employee.dao.EmployeeDAO;
import com.employee.model.Employee;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        EmployeeDAO employeeDAO = new EmployeeDAO();

        System.out.println("==================================");
        System.out.println("   EMPLOYEE MANAGEMENT SYSTEM");
        System.out.println("==================================");

        // 1. Add Employee
        System.out.println("\n===== ADD EMPLOYEE =====");

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Role: ");
        String role = sc.nextLine();

        Employee employee = new Employee(
                0, name, email, department, role
        );

        boolean result = employeeDAO.addEmployee(employee);

        if (result) {
            System.out.println("Employee registered successfully!");
        } else {
            System.out.println("Employee registration failed!");
        }

        // 2. View Employees
        employeeDAO.viewAllEmployees();

        // 3. Update Employee
        System.out.println("\n===== UPDATE EMPLOYEE =====");

        System.out.print("Enter Employee ID to update: ");
        int employeeId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter New Department: ");
        String newDepartment = sc.nextLine();

        System.out.print("Enter New Role: ");
        String newRole = sc.nextLine();

        boolean updated = employeeDAO.updateEmployee(
                employeeId, newDepartment, newRole
        );

        if (updated) {
            System.out.println("Employee updated successfully!");
        } else {
            System.out.println("Employee not found or update failed!");
        }

        // 4. Delete Employee
        System.out.println("\n===== DELETE EMPLOYEE =====");

        employeeDAO.viewAllEmployees();

        System.out.print("Enter Employee ID to delete: ");
        int deleteId = sc.nextInt();

        boolean deleted = employeeDAO.deleteEmployee(deleteId);

        if (deleted) {
            System.out.println("Employee deleted successfully!");
        } else {
            System.out.println("Employee not found or deletion failed!");
        }

        // Display final employee list
        System.out.println("\n===== FINAL EMPLOYEE LIST =====");

        employeeDAO.viewAllEmployees();

        sc.close();
    }
}


