package view;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import service.AdminQuizService;

public class CreateQuizPage extends Application {

    private AdminQuizService service = new AdminQuizService();

    @Override
    public void start(Stage stage) {
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setVgap(10);
        grid.setHgap(10);

        // Folder dropdown
        Label folderLabel = new Label("Select Folder:");
        ComboBox<String> folderCombo = new ComboBox<>();
        folderCombo.setItems(FXCollections.observableArrayList(service.getAllFolders()));
        folderCombo.setValue("POP");
        grid.add(folderLabel, 0, 0);
        grid.add(folderCombo, 1, 0);

        // Question + options
        Label questionLabel = new Label("Question:");
        TextField questionField = new TextField();
        grid.add(questionLabel, 0, 1);
        grid.add(questionField, 1, 1);

        Label aLabel = new Label("Option A:");
        TextField aField = new TextField();
        grid.add(aLabel, 0, 2);
        grid.add(aField, 1, 2);

        Label bLabel = new Label("Option B:");
        TextField bField = new TextField();
        grid.add(bLabel, 0, 3);
        grid.add(bField, 1, 3);

        Label cLabel = new Label("Option C:");
        TextField cField = new TextField();
        grid.add(cLabel, 0, 4);
        grid.add(cField, 1, 4);

        Label dLabel = new Label("Option D:");
        TextField dField = new TextField();
        grid.add(dLabel, 0, 5);
        grid.add(dField, 1, 5);

        Label correctLabel = new Label("Correct Option (a/b/c/d):");
        TextField correctField = new TextField();
        grid.add(correctLabel, 0, 6);
        grid.add(correctField, 1, 6);

        // Add Question Button
        Button addBtn = new Button("Add Question");
        grid.add(addBtn, 0, 7, 2, 1);
        GridPane.setHalignment(addBtn, javafx.geometry.HPos.CENTER);

        addBtn.setOnAction(e -> {
            String folder = folderCombo.getValue();
            if (folder == null || folder.isEmpty()) {
                showAlert(Alert.AlertType.ERROR, "Error", "Select a folder!");
                return;
            }
            String question = questionField.getText().trim();
            String a = aField.getText().trim();
            String b = bField.getText().trim();
            String c = cField.getText().trim();
            String d = dField.getText().trim();
            String correct = correctField.getText().trim();

            if (question.isEmpty() || a.isEmpty() || b.isEmpty() || c.isEmpty() || d.isEmpty() || correct.isEmpty()) {
                showAlert(Alert.AlertType.ERROR, "Error", "Fill all fields!");
                return;
            }

            // Get quiz_id from folder name
            int quizId = service.getQuizIdByFolder(folderCombo.getValue());
            service.addQuestion(quizId, question, a, b, c, d, correct);
            showAlert(Alert.AlertType.INFORMATION, "Success", "Question added!");
        });

        Scene scene = new Scene(grid, 600, 500);
        stage.setTitle("Admin - Create Quiz");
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