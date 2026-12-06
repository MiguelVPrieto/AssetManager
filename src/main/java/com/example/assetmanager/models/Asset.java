package com.example.assetmanager.models;

import com.example.assetmanager.utils.DatabaseManager;

public class Asset {
    protected int assetId;
    protected int userId;
    public String name;
    public String price;
    public int quantity;

    public Asset(int i, int id) {
        this.userId = id;
        this.assetId = DatabaseManager.getAssetId(i, this.userId);
        this.name = DatabaseManager.getAssetName(this.assetId);
        this.price = DatabaseManager.getAssetPrice(this.assetId);
        this.quantity = DatabaseManager.getAssetQuantity(this.assetId);
    }
}