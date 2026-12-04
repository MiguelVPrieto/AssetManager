package com.example.assetmanager.controllers;

import com.example.assetmanager.utils.ViewManager;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;

public class LoginController {
    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label errorLabel;

    // Login verification and redirection
    @FXML
    protected void login(ActionEvent e) {
        String username = usernameField.getText();
        String password = passwordField.getText();

        System.out.println(username);
        System.out.println(password);
    }

    // Load signup view
    @FXML
    protected void goToSignup (ActionEvent e) {
        try {
            ViewManager.switchView("signup.fxml");
        } catch (IOException err) {
            System.err.println(err.getMessage());
        }
    }

    // Load dashboard view
    @FXML
    protected void goToDashboard (ActionEvent e) {
        try {
            ViewManager.switchView("dashboard.fxml");
        } catch (IOException err) {
            System.err.println(err.getMessage());
        }
    }
}
