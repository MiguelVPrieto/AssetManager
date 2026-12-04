package com.example.assetmanager.controllers;

import com.example.assetmanager.utils.ViewManager;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;

public class SignupController {
    @FXML
    private TextField usernameField, emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label errorLabel;

    // Signup verification and redirection
    @FXML
    protected void signup(ActionEvent e) {

    }

    // Load login view
    @FXML
    protected void goToLogin(ActionEvent e) {
        try {
            ViewManager.switchView("login.fxml");
        } catch (IOException err) {
            System.err.println(err.getMessage());
        }
    }
}
