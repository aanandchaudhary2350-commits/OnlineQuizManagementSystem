package view;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import model.User;
import service.AuthService;
import javafx.scene.layout.VBox;
import view.BasePage;

public class LoginPage extends Application {

    private AuthService authService = new AuthService(); // service layer for login

    @Override
    public void start(Stage stage) {
        // GridPane layout
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setVgap(15);
        grid.setHgap(10);

        // Email
        Label emailLabel = new Label("Email:");
        TextField emailField = new TextField();
        emailField.setPromptText("Enter your email");
        grid.add(emailLabel, 0, 0);
        grid.add(emailField, 1, 0);

        // Password
        Label passwordLabel = new Label("Password:");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter password");
        grid.add(passwordLabel, 0, 1);
        grid.add(passwordField, 1, 1);

        // Buttons
        Button loginBtn = new Button("Login");
        loginBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;"); // green login button

        Button registerBtn = new Button("Register");
        Button forgotBtn = new Button("Forgot Password");

        HBox buttons = new HBox(10, loginBtn, registerBtn, forgotBtn);
        buttons.setAlignment(Pos.CENTER);
        grid.add(buttons, 0, 2, 2, 1);

        // ===== Create root VBox and add header from BasePage =====
        BasePage root = new BasePage();
        root.getChildren().add(grid); // login form added below header
        
        // Login button action
        loginBtn.setOnAction(e -> {
            String email = emailField.getText().trim();
            String password = passwordField.getText().trim();

            if(email.isEmpty() || password.isEmpty()) {
                showAlert(Alert.AlertType.ERROR, "Error", "Please enter email and password");
                return;
            }

            User user = authService.login(email, password);
            if(user != null) {
                stage.close();
                try {
                    if(user.getRole().equals("admin")) {
                        new AdminDashboard().start(new Stage());
                    } else {
                        new StudentDashboard().start(new Stage());
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            } else {
                showAlert(Alert.AlertType.ERROR, "Error", "Invalid email or password");
            }
        });

        // Register button action
        registerBtn.setOnAction(e -> {
            try {
                new RegisterPage().start(new Stage());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // Forgot password action
        forgotBtn.setOnAction(e -> {
            try {
                new ForgetPasswordPage().start(new Stage());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        Scene scene = new Scene(root, 500, 350);
        stage.setTitle("Quiz App - Login");
        stage.setScene(scene);
        stage.show();
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}