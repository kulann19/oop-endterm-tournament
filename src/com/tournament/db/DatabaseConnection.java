package com.tournament.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Centralized JDBC connection helper.
 * Change URL / USER / PASSWORD to match your local MySQL setup.
 */
public class DatabaseConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/tournament_db";
    private static final String USER = "root";
    private static final String PASSWORD = "your_password";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
