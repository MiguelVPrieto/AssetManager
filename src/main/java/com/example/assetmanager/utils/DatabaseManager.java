package com.example.assetmanager.utils;

import java.sql.*;


public class DatabaseManager {
    // Defining database settings
    private static final String URL = "jdbc:mysql://localhost:3306/assetmanager";
    private static final String USER = "assetmanager_app";
    private static final String PASSWORD = System.getenv("1234");

    // Method for creating database connection
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Check database for correct password
    public static String getPassword(String username) {
        String password = "";
        String sql = "SELECT password_hash FROM users WHERE username = ?";
        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ) {
            statement.setString(1, username);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    password = result.getString("password_hash");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return password;
    }
}
