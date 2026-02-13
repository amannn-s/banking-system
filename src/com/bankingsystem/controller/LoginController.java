package com.bankingsystem.controller;

import com.bankingsystem.App;
import com.bankingsystem.model.Role;
import com.bankingsystem.model.User;
import com.bankingsystem.service.AuthService;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label statusLabel;

    private final AuthService authService = new AuthService();

    @FXML
    public void handleLogin() {
        try {
            User user = authService.login(usernameField.getText().trim(), passwordField.getText().trim());
            if (user.getRole() == Role.ADMIN) {
                App.showScene("/com/bankingsystem/view/admin.fxml", "Admin Dashboard");
            } else {
                App.showScene("/com/bankingsystem/view/customer.fxml", "Customer Dashboard");
            }
        } catch (Exception ex) {
            statusLabel.setText(ex.getMessage());
        }
    }
}
