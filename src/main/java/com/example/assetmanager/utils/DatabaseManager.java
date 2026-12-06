package com.example.assetmanager.utils;

import java.sql.*;


public class DatabaseManager {
    // Defining database settings
    private static final String URL = "jdbc:mysql://localhost:3306/assetmanager";
    private static final String USER = "assetmanager_app";
    private static final String PASSWORD = System.getenv("DB_PASSWORD");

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

    public static String getEmail(String username) {
        String email = "";
        String sql = "SELECT email FROM users WHERE username = ?";
        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ) {
            statement.setString(1, username);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    email = result.getString("email");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return email;
    }

    public static int getId(String username) {
        int id = -1;
        String sql = "SELECT id FROM users WHERE username = ?";
        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ) {
            statement.setString(1, username);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    id = result.getInt("id");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return id;
    }

    public static boolean emailValid(String email) {
        String sql = "SELECT * FROM users WHERE email = ?";
        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ) {
            statement.setString(1, email);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return false;
                } else {
                    return true;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static boolean usernameValid(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";
        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            statement.setString(1, username);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return false;
                } else {
                    return true;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static boolean createUser(String username, String email, String password) {
        String sql = """
            INSERT INTO users (username, email, password_hash)
            VALUES (?, ?, ?)
        """;
        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            statement.setString(1, username);
            statement.setString(2, email);
            statement.setString(3, password);

            int affectedRows = statement.executeUpdate();

            if (affectedRows > 0) return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
