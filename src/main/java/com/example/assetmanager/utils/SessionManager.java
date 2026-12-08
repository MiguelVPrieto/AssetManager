package com.example.assetmanager.utils;

import com.example.assetmanager.models.User;

public class SessionManager {
    private static User currentUser;

    public static void setCurrentUser(User user) {
        currentUser = user;
    }

    public static User getCurrentUser() {
        return currentUser;
    }

    public static boolean isLoggedIn() {
        return (currentUser != null);
    }

    public static void logout() {
        currentUser = null;
    }

    public static void updateCurrentUser(User user) {
        currentUser = user;
    }
}
