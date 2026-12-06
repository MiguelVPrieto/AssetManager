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
    @FXML
    protected Label usernameLabel, emailLabel, assetCountLabel, assetCountBadge, positionValueLabel, addAssetErrorLabel;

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
        addAssetOverlay.setVisible(true);
    }

    @FXML
    protected void closeAddAssetDialog(ActionEvent e) {
        addAssetOverlay.setVisible(false);
    }

    @FXML
    protected void addAsset(ActionEvent e) {

    }

    protected void setUser(User user) {
        String username = user.getUsername();
        String email = user.getEmail();

        usernameLabel.setText(username);
        emailLabel.setText(email);
    }

    @FXML
    private void initialize() {
        User user = SessionManager.getCurrentUser();
        if (user != null) {
            setUser(user);
        } else return;

        assetCountLabel.setText(String.valueOf(user.getNumberAssets()));
        assetCountBadge.setText(String.valueOf(user.getNumberAssets()));
        loadAssets(user);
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
    protected void loadAssets(User user) {
        int numberAssets = user.getNumberAssets();
        Asset[] assets = user.getAssets();

        if (numberAssets > 0) {
            emptyState.setVisible(false);

            for (Asset asset : assets) {
                addAssetRow(asset);
            }
        }
    }

    protected void addAssetRow(Asset asset) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/example/assetmanager/views/asset-row.fxml"));

            Parent row = loader.load();

            Label nameLabel = (Label) loader.getNamespace().get("nameLabel");
            Label priceLabel = (Label) loader.getNamespace().get("priceLabel");
            Label quantityLabel = (Label) loader.getNamespace().get("quantityLabel");
            Button deleteButton = (Button) loader.getNamespace().get("deleteButton");

            nameLabel.setText(asset.name);
            priceLabel.setText(asset.price);
            quantityLabel.setText(String.valueOf(asset.quantity));

            deleteButton.setOnAction(e -> assetList.getChildren().remove(row));

            assetList.getChildren().add(row);
        } catch (IOException err) {
            System.err.println(err.getMessage());
        }
    }
}
