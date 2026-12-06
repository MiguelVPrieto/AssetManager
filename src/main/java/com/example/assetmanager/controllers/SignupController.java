package com.example.assetmanager.controllers;

import com.example.assetmanager.utils.ViewManager;
import com.example.assetmanager.services.AuthenticationService;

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
    private PasswordField passwordField, confirmPasswordField;

    @FXML
    private Label errorLabel;

    // Signup verification and redirection
    @FXML
    protected void signup(ActionEvent e) {
        String username, email, password, confirmPassword;
        username = usernameField.getText();
        email = emailField.getText();
        password = passwordField.getText();
        confirmPassword = confirmPasswordField.getText();

        if (!password.equals(confirmPassword)) {
            errorLabel.setText("Passwords do not match");
            errorLabel.setVisible(true);
            errorLabel.setManaged(true);
            return;
        }

        int state = AuthenticationService.createAccount(username, email, password);

        switch (state) {
            case -1:
                errorLabel.setText("Error creating user");
                errorLabel.setVisible(true);
                errorLabel.setManaged(true);
                break;
            case 0:
                goToLogin();
                break;
            case 1:
                errorLabel.setText("Username is already used");
                errorLabel.setVisible(true);
                errorLabel.setManaged(true);
                break;
            case 2:
                errorLabel.setText("Account already exists");
                errorLabel.setVisible(true);
                errorLabel.setManaged(true);
                break;
            case 3:
                errorLabel.setText("Username is too long");
                errorLabel.setVisible(true);
                errorLabel.setManaged(true);
                break;
            case 4:
                errorLabel.setText("All fields must be filled in");
                errorLabel.setVisible(true);
                errorLabel.setManaged(true);
                break;
            case 5:
                errorLabel.setText("Password is too long");
                errorLabel.setVisible(true);
                errorLabel.setManaged(true);
                break;
            case 6:
                errorLabel.setText("Email is too long");
                errorLabel.setVisible(true);
                errorLabel.setManaged(true);
                break;
        }
    }

    // Load login view
    @FXML
    protected void goToLogin() {
        try {
            ViewManager.switchView("login.fxml");
        } catch (IOException err) {
            System.err.println(err.getMessage());
        }
    }
}
