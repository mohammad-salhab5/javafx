package org.example3.progfx;

import org.example3.progfx.DatabaseConnection;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example3.progfx.PasswordUtils;
import org.example3.progfx.LoginController;



import java.sql.Connection;
import java.sql.PreparedStatement;

public class SignupController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private TextField emailField;
    @FXML private ComboBox<String> roleComboBox;
    
    private Stage stage;
    
    public void setStage(Stage stage) {
        this.stage = stage;
    }
    
    @FXML
    private void initialize() {
        roleComboBox.getItems().addAll("admin", "staff", "student");
        roleComboBox.setValue("student");
    }
    
    @FXML
    private void handleSignup() {
        String username = usernameField.getText();
        String password = passwordField.getText();
        String confirmPassword = confirmPasswordField.getText();
        String email = emailField.getText();
        String role = roleComboBox.getValue();
        
        if (username.isEmpty() || password.isEmpty() || email.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Error", "Please fill all fields");
            return;
        }
        
        if (!password.equals(confirmPassword)) {
            showAlert(Alert.AlertType.ERROR, "Error", "Passwords do not match");
            return;
        }
        
        if (!PasswordUtils.isValidPassword(password)) {
            showAlert(Alert.AlertType.ERROR, "Error", 
                "Password must be at least 8 characters with uppercase, lowercase, number and special character");
            return;
        }
        
        try {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "INSERT INTO Users (username, password, email, role) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, PasswordUtils.hashPassword(password));
            stmt.setString(3, email);
            stmt.setString(4, role);
            
            int rowsAffected = stmt.executeUpdate();
            if (rowsAffected > 0) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "User registered successfully");
                handleBackToLogin();
            }
        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Error", "Username or email already exists");
        }
    }
    
    @FXML
    private void handleBackToLogin() {
        try {
            //"/view/LoginView.fxml"
            FXMLLoader loader = new FXMLLoader(org.example3.progfx.LoginController.class.getResource("/view/LoginView.fxml"));

            Parent root = loader.load();
            org.example3.progfx.LoginController controller = loader.getController();
            controller.setStage(stage);
            
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setTitle("Login - Library Management System");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}