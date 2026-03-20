package view;

import javafx.application.Application;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import service.DBConnection;
import view.BasePage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ViewMarksPage extends Application {

    private int studentId; // 0 for admin, >0 for student-specific view

    public ViewMarksPage() { this.studentId = 0; } // default admin
    public ViewMarksPage(int studentId) { this.studentId = studentId; }

    @Override
    public void start(Stage stage) {

        // ===== Table =====
        TableView<Mark> table = new TableView<>();

        TableColumn<Mark, String> nameCol = new TableColumn<>("Student Name");
        nameCol.setCellValueFactory(data -> data.getValue().nameProperty());

        TableColumn<Mark, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(data -> data.getValue().emailProperty());

        TableColumn<Mark, Integer> marksCol = new TableColumn<>("Marks");
        marksCol.setCellValueFactory(data -> data.getValue().marksProperty().asObject());

        table.getColumns().addAll(nameCol, emailCol, marksCol);

        // ===== Load Data from DB =====
        loadMarks(table);

        // ===== Header =====
        VBox root = new VBox(15);
        root.getChildren().add(new BasePage().createHeader());

        Label title = new Label(studentId == 0 ? "All Students Marks" : "My Marks");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        VBox.setMargin(title, new javafx.geometry.Insets(10,0,0,0));

        root.getChildren().addAll(title, table);
        root.setStyle("-fx-padding: 15px;");

        // ===== Scene =====
        Scene scene = new Scene(root, 600, 400);
        stage.setTitle(studentId == 0 ? "View All Marks" : "View My Marks");
        stage.setScene(scene);
        stage.show();
    }

    // ===== Load marks from database =====
    private void loadMarks(TableView<Mark> table) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql;
            PreparedStatement pst;

            if(studentId == 0) {
                // Admin: show all students
                sql = "SELECT fullname, email, marks FROM users WHERE role='student'";
                pst = conn.prepareStatement(sql);
            } else {
                // Student: show only their own marks
                sql = "SELECT fullname, email, marks FROM users WHERE role='student' AND id=?";
                pst = conn.prepareStatement(sql);
                pst.setInt(1, studentId);
            }

            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                table.getItems().add(new Mark(
                        rs.getString("fullname"),
                        rs.getString("email"),
                        rs.getInt("marks")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ===== Model Class =====
    public static class Mark {
        private final SimpleStringProperty name;
        private final SimpleStringProperty email;
        private final SimpleIntegerProperty marks;

        public Mark(String name, String email, int marks) {
            this.name = new SimpleStringProperty(name);
            this.email = new SimpleStringProperty(email);
            this.marks = new SimpleIntegerProperty(marks);
        }

        public String getName() { return name.get(); }
        public String getEmail() { return email.get(); }
        public int getMarks() { return marks.get(); }

        public SimpleStringProperty nameProperty() { return name; }
        public SimpleStringProperty emailProperty() { return email; }
        public SimpleIntegerProperty marksProperty() { return marks; }
    }

    public static void main(String[] args) {
        launch(args);
    }
}