package com.example.assetmanager.utils;

import com.example.assetmanager.models.Asset;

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
                do {
                    result.next();
                    i--;
                } while (i >= 0);
                assetId = result.getInt("assetId");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return assetId;
    }

    public static int getAssetId(String ticker, int userId) {
        String sql = "SELECT assetId FROM assets WHERE userId = ? AND ticker = ?";
        int assetId = -1;
        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            statement.setInt(1, userId);
            statement.setString(2, ticker);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    assetId = result.getInt("assetId");
                }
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

    public static float getAssetPrice(int assetId) {
        String sql = "SELECT price FROM assets WHERE assetId = ?";
        float assetPrice = 0.0f;
        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            statement.setInt(1, assetId);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    assetPrice = result.getFloat("price");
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

    public static String getAssetTicker(int assetId) {
        String sql = "SELECT ticker FROM assets WHERE assetId = ?";
        String assetTicker = "";
        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            statement.setInt(1, assetId);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    assetTicker = result.getString("ticker");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return assetTicker;
    }

    public static boolean addAsset(Asset asset) {
        String sql = """
INSERT INTO assets (userId, name, quantity, price, ticker)
VALUES (?, ?, ?, ?, ?)
""";
        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            statement.setInt(1, asset.getUserId());
            statement.setString(2, asset.name);
            statement.setInt(3, asset.quantity);
            statement.setFloat(4, asset.price);
            statement.setString(5, asset.ticker);
            int affectedRows = statement.executeUpdate();

            if (affectedRows > 0) return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public static int alreadyAdded(String ticker, int userId) {
        String sql = "SELECT assetId FROM assets WHERE ticker = ? AND userId = ?";
        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            statement.setString(1, ticker);
            statement.setInt(2, userId);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return result.getInt("assetId");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }

    public static boolean setNumberAssets(int numberAssets, int userId) {
        String sql = """
UPDATE users
SET numberAssets = ?
WHERE id = ?
""";
        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            statement.setInt(1, numberAssets);
            statement.setInt(2, userId);
            int affectedRows = statement.executeUpdate();

            if (affectedRows > 0) return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public static boolean updateAsset(int assetId, int assetQuantity, float assetPrice) {
        String sql = """
UPDATE assets
SET quantity = ?, price = ?
WHERE assetId = ?
""";
        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            statement.setInt(1, assetQuantity);
            statement.setFloat(2, assetPrice);
            statement.setInt(3, assetId);
            int affectedRows = statement.executeUpdate();

            if (affectedRows > 0) return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    public static boolean deleteAsset(int assetId) {
        String sql = "DELETE FROM assets WHERE assetId = ?";
        try (
                Connection connection = getConnection();
                PreparedStatement statement = connection.prepareStatement(sql);
        ) {
            statement.setInt(1, assetId);
            int affectedRows = statement.executeUpdate();

            if (affectedRows > 0) return true;
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
}
