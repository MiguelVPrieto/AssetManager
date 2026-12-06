package com.example.assetmanager.models;

import com.example.assetmanager.utils.DatabaseManager;

public class User {
    protected String username;
    protected String email;
    protected int id;

    public User(String username) {
        this.username = username;
        this.email = DatabaseManager.getEmail(this.username);
        this.id = DatabaseManager.getId(this.username);
    }

    public String getUsername() {
        return this.username;
    }

    public String getEmail() {
        return this.email;
    }

    public int getId() {
        return this.id;
    }
}
