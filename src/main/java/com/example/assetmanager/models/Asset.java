package com.example.assetmanager.models;

import com.example.assetmanager.utils.DatabaseManager;

public class Asset {
    protected int assetId;
    protected int userId;
    public String name;
    public String ticker;
    public int quantity;
    public float price;

    public Asset(int i, int id) {
        this.userId = id;
        this.assetId = DatabaseManager.getAssetId(i, this.userId);
        this.name = DatabaseManager.getAssetName(this.assetId);
        this.price = DatabaseManager.getAssetPrice(this.assetId);
        this.quantity = DatabaseManager.getAssetQuantity(this.assetId);
        this.ticker = DatabaseManager.getAssetTicker(this.assetId);
    }

    public Asset(int userId, String name, String ticker, int quantity, float price) {
        this.assetId = -1;
        this.userId = userId;
        this.name = name;
        this.ticker = ticker;
        this.quantity = quantity;
        this.price = price;
    }

    public void setAssetId(int assetId) {
        this.assetId = assetId;
    }

    public int getUserId() {
        return this.userId;
    }

    public int getAssetId() {
        return this.assetId;
    }
}