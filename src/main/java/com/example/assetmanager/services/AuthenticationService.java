package com.example.assetmanager.services;

import com.example.assetmanager.utils.DatabaseManager;

public class AuthenticationService {
    public static int authenticateCredentials(String username, String password) {
        if (username.length() >= 50) return 3;
        if (username.isEmpty()) return -1;
        if (password.length() >= 255) return 4;
        if (password.isEmpty()) return 5;

        String dPassword = DatabaseManager.getPassword(username);

        if (dPassword == "") return 2;
        if (dPassword != password) return 1;
        return 0;
    }
}
