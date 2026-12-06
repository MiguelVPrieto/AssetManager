package com.example.assetmanager.services;

import com.example.assetmanager.utils.DatabaseManager;

public class AuthenticationService {
    public static int authenticateCredentials(String username, String password) {
        if (username.length() >= 50) return 3;
        if (username.isEmpty()) return -1;
        if (password.length() >= 255) return 4;
        if (password.isEmpty()) return 5;

        boolean valid = DatabaseManager.usernameValid(username);
        if (valid) {
            return 2;
        }

        String dPassword = DatabaseManager.getPassword(username);

        if (!dPassword.equals(password)) return 1;
        return 0;
    }

    public static int createAccount(String username, String email, String password) {
        if (username.length() >= 50) return 3;
        if (username.isEmpty()) return 4;
        if (password.length() >= 255) return 5;
        if (password.isEmpty()) return 4;
        if (email.length() >= 255) return 6;
        if (email.isEmpty()) return 4;

        boolean valid;
        valid = DatabaseManager.emailValid(email);
        if (!valid) return 2;

        valid = DatabaseManager.usernameValid(username);
        if (!valid) return 1;

        valid = DatabaseManager.createUser(username, email, password);
        if (!valid) return -1;

        return 0;
    }
}
