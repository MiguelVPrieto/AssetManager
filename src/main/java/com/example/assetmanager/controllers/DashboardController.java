package com.example.assetmanager.controllers;

import com.example.assetmanager.models.Asset;
import com.example.assetmanager.models.User;
import com.example.assetmanager.utils.DatabaseManager;
import com.example.assetmanager.utils.SessionManager;
import com.example.assetmanager.utils.ViewManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

import java.io.IOException;

public class DashboardController {
    protected static User user = SessionManager.getCurrentUser();

    @FXML
    protected Label usernameLabel, emailLabel, assetCountLabel, assetCountBadge, positionValueLabel, addAssetErrorLabel, totalValueLabel, largestHoldingLabel;

    @FXML
    protected VBox emptyState, assetList;

    @FXML
    protected StackPane addAssetOverlay;

    @FXML
    protected TextField assetNameField, assetTickerField, assetPriceField, assetQuantityField;

    @FXML
    protected void logout(ActionEvent e) {
        SessionManager.logout();
        goToLogin();
    }

    @FXML
    protected void showAddAssetDialog(ActionEvent e) {
        assetNameField.clear();
        assetTickerField.clear();
        assetPriceField.clear();
        assetQuantityField.clear();
        addAssetErrorLabel.setVisible(false);
        addAssetErrorLabel.setManaged(false);

        addAssetOverlay.setVisible(true);
        assetNameField.requestFocus();
    }

    @FXML
    protected void closeAddAssetDialog(ActionEvent e) {
        addAssetOverlay.setVisible(false);
    }

    protected void closeAddAssetDialog() {
        addAssetOverlay.setVisible(false);
    }

    @FXML
    protected void addAsset(ActionEvent e) {
        String name = assetNameField.getText().trim();
        String ticker = assetTickerField.getText().trim();
        String price = assetPriceField.getText().trim();
        String quantity = assetQuantityField.getText().trim();

        float priceNum = Float.parseFloat(price);
        int quantityNum = Integer.parseInt(quantity);

        int userId = user.getId();

        int assetId = DatabaseManager.alreadyAdded(ticker, userId);
        if (assetId == -1) {
            Asset asset = new Asset(userId, name, ticker, quantityNum, priceNum);
            DatabaseManager.addAsset(asset);
            asset.setAssetId(DatabaseManager.getAssetId(ticker, userId));
            int numberAssets = user.getNumberAssets();
            numberAssets++;
            DatabaseManager.setNumberAssets(numberAssets, userId);
        } else {
            int assetQuantity = DatabaseManager.getAssetQuantity(assetId);
            float assetPrice = DatabaseManager.getAssetPrice(assetId);

            float newAssetPrice = ((assetQuantity*assetPrice)+(quantityNum*priceNum))/(quantityNum+assetQuantity);
            int newAssetQuantity = assetQuantity+quantityNum;
            DatabaseManager.updateAsset(assetId, newAssetQuantity, newAssetPrice);
        }

        user.updateNumberAssets();
        SessionManager.updateCurrentUser(user);
        closeAddAssetDialog();
        initialize();
    }

    protected void setUser(User user) {
        String username = user.getUsername();
        String email = user.getEmail();

        usernameLabel.setText(username);
        emailLabel.setText(email);
    }

    @FXML
    private void initialize() {
        clearAssetRows();
        if (user != null) {
            setUser(user);
        } else return;

        assetCountLabel.setText(String.valueOf(user.getNumberAssets()));
        assetCountBadge.setText(String.valueOf(user.getNumberAssets()));
        float value = loadAssets(user);
        totalValueLabel.setText(String.valueOf(value));
        //largestHoldingLabel.setText(largestHolding());
    }

    // Load login view
    protected void goToLogin() {
        try {
            ViewManager.switchView("login.fxml");
        } catch (IOException err) {
            System.err.println(err.getMessage());
        }
    }

    // Load assets from current user
    protected float loadAssets(User user) {
        int numberAssets = user.getNumberAssets();
        Asset[] assets = user.getAssets();
        float totalValue = 0.00f;

        if (numberAssets > 0) {
            emptyState.setVisible(false);

            for (int i = 0; i < numberAssets; i++) {
                addAssetRow(assets[i]);
                totalValue += (assets[i].price * assets[i].quantity);
            }
        }

        return totalValue;
    }

    protected void addAssetRow(Asset asset) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/example/assetmanager/views/asset-row.fxml"));

            Parent row = loader.load();

            Label nameLabel = (Label) loader.getNamespace().get("nameLabel");
            Label priceLabel = (Label) loader.getNamespace().get("priceLabel");
            Label quantityLabel = (Label) loader.getNamespace().get("quantityLabel");
            Label valueLabel = (Label) loader.getNamespace().get("valueLabel");
            Button deleteButton = (Button) loader.getNamespace().get("deleteButton");

            nameLabel.setText(asset.name);
            priceLabel.setText(String.valueOf(asset.price));
            quantityLabel.setText(String.valueOf(asset.quantity));
            valueLabel.setText(String.valueOf(asset.price*asset.quantity));

            deleteButton.setOnAction(e -> deleteAssetRow(row, asset.getAssetId()));

            assetList.getChildren().add(row);
        } catch (IOException err) {
            System.err.println(err.getMessage());
        }
    }

    protected void deleteAssetRow(Parent row, int assetId) {
        assetList.getChildren().remove(row);
        DatabaseManager.deleteAsset(assetId);
        int numberAssets = user.getNumberAssets();
        numberAssets--;
        DatabaseManager.setNumberAssets(numberAssets, user.getId());
        user.updateNumberAssets();
        SessionManager.updateCurrentUser(user);
        initialize();
    }

    protected void clearAssetRows() {
        assetList.getChildren().clear();
        emptyState.setVisible(true);
    }

    protected String largestHolding() {
        Asset[] assets = user.getAssets();
        float maxi = 0.00f;
        String ticker = "—";
        for (Asset asset : assets) {
            float value = asset.price * asset.quantity;
            if (value > maxi) {
                maxi = value;
                ticker = asset.ticker;
            }
        }
        return ticker;
    }
}
