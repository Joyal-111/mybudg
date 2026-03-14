package com.mybudg;

import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private TextField emailField; // Added emailField as per instruction
    @FXML private PasswordField passwordField;

    private final UserDAO userDAO = new UserDAO();
    private double xOffset = 0;
    private double yOffset = 0;

    public void initialize() {
        // No titleBar anymore, dragging handled by main container if added
    }

    @FXML
    private void closeWindow(ActionEvent event) {
        System.exit(0);
    }

    @FXML
    private void minimizeWindow(ActionEvent event) {
        Stage stage = (Stage) usernameField.getScene().getWindow();
        stage.setIconified(true);
    }

    @FXML
    private void handleLogin(ActionEvent event) throws IOException {
        String username = usernameField.getText();
        String password = passwordField.getText();

        int userId = userDAO.login(username, password);
        if (userId != -1) {
            UserSession.initialize(userId, username);
            switchToMain();
        } else {
            showAlert(Alert.AlertType.ERROR, "Login Failed", "Invalid username or password.");
        }
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    @FXML
    private void handleSignUp() throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource("signup.fxml"));
        usernameField.getScene().setRoot(root);
    }

    private void switchToMain() throws IOException {
        Stage stage = (Stage) usernameField.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource("main.fxml"));
        stage.getScene().setRoot(root);
        if (!stage.isMaximized()) {
            stage.setWidth(1000);
            stage.setHeight(700);
            stage.centerOnScreen();
        }
    }
}
