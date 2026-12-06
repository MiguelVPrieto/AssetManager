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

    public static int getNumberAssets(String username) {
        String sql = "SELECT numberAssets FROM users WHERE username = ?";
        int numberAssets = 0;
        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ) {
            statement.setString(1, username);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    numberAssets = result.getInt("numberAssets");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return numberAssets;
    }

    public static int getAssetId(int i, int userId) {
        String sql = "SELECT assetId FROM assets WHERE userId = ?";
        int assetId = -1;
        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
                ) {
            statement.setInt(1, userId);
            try (ResultSet result = statement.executeQuery()) {
                while (i > 0) {
                    result.next();
                    i--;
                }
                assetId = result.getInt("assetId");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return assetId;
    }

    public static String getAssetName(int assetId) {
        String sql = "SELECT name FROM assets WHERE assetId = ?";
        String assetName = "";
        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            statement.setInt(1, assetId);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    assetName = result.getString("name");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return assetName;
    }

    public static String getAssetPrice(int assetId) {
        String sql = "SELECT price FROM assets WHERE assetId = ?";
        String assetPrice = "";
        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            statement.setInt(1, assetId);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    assetPrice = result.getString("price");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return assetPrice;
    }

    public static int getAssetQuantity(int assetId) {
        String sql = "SELECT quantity FROM assets WHERE assetId = ?";
        int assetQuantity = 0;
        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            statement.setInt(1, assetId);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    assetQuantity = result.getInt("quantity");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return assetQuantity;
    }
}
