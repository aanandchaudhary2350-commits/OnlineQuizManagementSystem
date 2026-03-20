package view;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import service.AuthService;

import javafx.scene.layout.VBox;
import view.BasePage;

public class ForgetPasswordPage {
	
    private AuthService authService = new AuthService();

    public void start(Stage stage) {
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setVgap(10);
        grid.setHgap(10);

        Label emailLabel = new Label("Registered Email:");
        TextField emailField = new TextField();
        emailField.setPromptText("Enter your email");
        grid.add(emailLabel, 0, 0);
        grid.add(emailField, 1, 0);

        Label newPassLabel = new Label("New Password:");
        PasswordField newPassField = new PasswordField();
        newPassField.setPromptText("Enter new password");
        grid.add(newPassLabel, 0, 1);
        grid.add(newPassField, 1, 1);

        Button resetBtn = new Button("Reset Password");
        resetBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        grid.add(resetBtn, 0, 2, 2, 1);
        GridPane.setHalignment(resetBtn, javafx.geometry.HPos.CENTER);

        // --- VBox root with header ---
        VBox root = new VBox(15); // spacing between header and form
        root.setAlignment(Pos.TOP_CENTER);
        root.getChildren().add(new BasePage().createHeader()); // add header
        root.getChildren().add(grid); // add form below header
        root.setStyle("-fx-padding: 15px;");

        // --- Reset button action ---
        resetBtn.setOnAction(e -> {
            String email = emailField.getText().trim();
            String newPassword = newPassField.getText().trim();

            if(email.isEmpty() || newPassword.isEmpty()) {
                showAlert(Alert.AlertType.ERROR, "Error", "Please fill all fields");
                return;
            }

            boolean success = authService.resetPassword(email, newPassword);
            if(success) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Password updated successfully!");
                stage.close();
            } else {
                showAlert(Alert.AlertType.ERROR, "Error", "Email not found!");
            }
        });

        Scene scene = new Scene(root, 400, 300);
        stage.setTitle("Quiz App - Forgot Password");
        stage.setScene(scene);
        stage.show();
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
}