package com.example.assetmanager.models;

import com.example.assetmanager.utils.DatabaseManager;

public class User {
    public int maxAssetNumber = 9999;

    protected String username;
    protected String email;
    protected int id;
    protected int numberAssets;

    protected Asset[] assets = new Asset[maxAssetNumber];

    public User(String username) {
        this.username = username;
        this.email = DatabaseManager.getEmail(this.username);
        this.id = DatabaseManager.getId(this.username);
        this.numberAssets = DatabaseManager.getNumberAssets(this.username);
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

    public int getNumberAssets() {
        return this.numberAssets;
    }

    public Asset[] getAssets() {
        for (int i = 0; i < numberAssets; i++) {
            Asset asset = new Asset(i, id);
            assets[i] = asset;
        }

        return assets;
    }

    public void updateNumberAssets() {
        this.numberAssets = DatabaseManager.getNumberAssets(this.username);
    }
}
