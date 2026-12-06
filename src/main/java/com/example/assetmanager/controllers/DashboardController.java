package com.example.assetmanager.controllers;

import com.example.assetmanager.models.User;
import com.example.assetmanager.utils.DatabaseManager;
import com.example.assetmanager.utils.SessionManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class DashboardController {
    @FXML
    protected Label usernameLabel;

    @FXML
    protected Label emailLabel;

    @FXML
    protected void logout(ActionEvent e) {

    }

    @FXML
    protected void showAddAssetDialog(ActionEvent e) {

    }

    @FXML
    protected void closeAddAssetDialog(ActionEvent e) {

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
        }
    }
}
