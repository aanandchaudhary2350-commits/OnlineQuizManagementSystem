package view;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import service.DBConnection;
import javafx.scene.layout.VBox;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RegisterPage extends Application {

    @Override
    public void start(Stage stage) {
        // Layout
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);

        // Full Name
        Label nameLabel = new Label("Full Name:");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter full name");
        grid.add(nameLabel, 0, 0);
        grid.add(nameField, 1, 0);

        // Email
        Label emailLabel = new Label("Email:");
        TextField emailField = new TextField();
        emailField.setPromptText("Enter email");
        grid.add(emailLabel, 0, 1);
        grid.add(emailField, 1, 1);

        // Address
        Label addressLabel = new Label("Address:");
        TextField addressField = new TextField();
        addressField.setPromptText("Enter address");
        grid.add(addressLabel, 0, 2);
        grid.add(addressField, 1, 2);

        // Mobile No.
        Label mobileLabel = new Label("Mobile No.:");
        TextField mobileField = new TextField();
        mobileField.setPromptText("Enter mobile number");
        grid.add(mobileLabel, 0, 3);
        grid.add(mobileField, 1, 3);

        // Role dropdown
        Label roleLabel = new Label("Role:");
        ComboBox<String> roleBox = new ComboBox<>();
        roleBox.getItems().addAll("Admin", "Student");
        roleBox.setValue("Student"); // default
        grid.add(roleLabel, 0, 4);
        grid.add(roleBox, 1, 4);

        // College ID (Student only)
        Label collegeLabel = new Label("College ID:");
        TextField collegeField = new TextField();
        collegeField.setPromptText("Enter college ID");
        grid.add(collegeLabel, 0, 5);
        grid.add(collegeField, 1, 5);

        // Password
        Label passwordLabel = new Label("Password:");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter password");
        grid.add(passwordLabel, 0, 6);
        grid.add(passwordField, 1, 6);

        // Hide college field if admin selected
        roleBox.setOnAction(e -> {
            if(roleBox.getValue().equals("Admin")) {
                collegeLabel.setVisible(false);
                collegeField.setVisible(false);
            } else {
                collegeLabel.setVisible(true);
                collegeField.setVisible(true);
            }
        });

        // Buttons
        Button saveBtn = new Button("Register");
        saveBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;"); // green button
        grid.add(saveBtn, 1, 7);

        // Create root VBox
        VBox root = new VBox(15); // 15 is spacing between header and form
        root.getChildren().add(new BasePage().createHeader()); // add header
        root.getChildren().add(grid); // add your registration form
        root.setStyle("-fx-padding: 15px;");
        
        // Button action
        saveBtn.setOnAction(e -> {
            String fullname = nameField.getText().trim();
            String email = emailField.getText().trim();
            String address = addressField.getText().trim();
            String mobile = mobileField.getText().trim();
            String role = roleBox.getValue().toLowerCase();
            String collegeId = collegeField.getText().trim();
            String password = passwordField.getText().trim();

            if(fullname.isEmpty() || email.isEmpty() || mobile.isEmpty() || password.isEmpty() || (role.equals("student") && collegeId.isEmpty())) {
                showAlert(Alert.AlertType.ERROR, "Error", "Please fill all required fields");
                return;
            }

            // Save to database
            try (Connection conn = DBConnection.getConnection()) {
                String sql = "INSERT INTO users(fullname,email,address,mobile_no,role,college_id,password) VALUES(?,?,?,?,?,?,?)";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, fullname);
                pst.setString(2, email);
                pst.setString(3, address);
                pst.setString(4, mobile);
                pst.setString(5, role);
                pst.setString(6, role.equals("student") ? collegeId : null);
                pst.setString(7, password);
                pst.executeUpdate();

                showAlert(Alert.AlertType.INFORMATION, "Success", "User registered successfully!");
                stage.close();

            } catch (SQLException ex) {
                ex.printStackTrace();
                showAlert(Alert.AlertType.ERROR, "Database Error", ex.getMessage());
            }
        });

        // Scene setup
        Scene scene = new Scene(root, 500, 500);
        stage.setTitle("Quiz App - Register");
        stage.setScene(scene);
        stage.show();
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
