

package com.employee.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/employee_tracker";

    public static Connection getConnection() {

        String username = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if (username == null || password == null) {
            System.out.println("Database credentials not configured!");
            return null;
        }

        try {
            Connection connection = DriverManager.getConnection(
                    URL,
                    username,
                    password
            );

            return connection;

        } catch (SQLException e) {
            System.out.println("Database connection failed: "
                    + e.getMessage());

            return null;
        }
    }
}

