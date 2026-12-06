package com.example.assetmanager.controllers;

import com.example.assetmanager.models.User;
import com.example.assetmanager.utils.SessionManager;
import com.example.assetmanager.utils.ViewManager;
import com.example.assetmanager.services.AuthenticationService;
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

    private String username;

    // Login verification and redirection
    @FXML
    protected void login(ActionEvent e) {
        username = usernameField.getText();
        String password = passwordField.getText();

        int state = AuthenticationService.authenticateCredentials(username, password);

        switch (state) {
            case 0:
                User user = new User(username);
                SessionManager.setCurrentUser(user);
                goToDashboard();
                break;
            case 1:
                errorLabel.setText("Wrong username and/or password");
                errorLabel.setVisible(true);
                errorLabel.setManaged(true);
                break;
            case 2:
                errorLabel.setText("Account does not exist");
                errorLabel.setVisible(true);
                errorLabel.setManaged(true);
                break;
            case 3:
                errorLabel.setText("Username is too long");
                errorLabel.setVisible(true);
                errorLabel.setManaged(true);
                break;
            case 4:
                errorLabel.setText("Password is too long");
                errorLabel.setVisible(true);
                errorLabel.setManaged(true);
                break;
            case 5:
                errorLabel.setText("Please insert a password to login");
                errorLabel.setVisible(true);
                errorLabel.setManaged(true);
                break;
            default:
                errorLabel.setVisible(false);
                errorLabel.setManaged(false);
                break;
        }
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
    protected void goToDashboard () {
        try {
            ViewManager.switchView("dashboard.fxml");
        } catch (IOException err) {
            System.err.println(err.getMessage());
        }
    }
}
