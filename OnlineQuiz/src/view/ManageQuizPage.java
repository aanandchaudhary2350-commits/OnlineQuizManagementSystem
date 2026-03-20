package view;

import javafx.application.Application;
import javafx.collections.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import service.AdminQuizService;

public class ManageQuizPage extends Application {

    private AdminQuizService service = new AdminQuizService();
    private TableView<String[]> table = new TableView<>();

    @Override
    public void start(Stage stage) {

        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        // Folder ComboBox
        ComboBox<String> folderCombo = new ComboBox<>();
        folderCombo.setItems(FXCollections.observableArrayList(service.getAllFolders()));

        // Load questions when folder selected
        folderCombo.setOnAction(e -> {
            String folder = folderCombo.getValue();
            int quizId = service.getQuizIdByFolder(folder);

            ObservableList<String[]> data = FXCollections.observableArrayList(
                    service.getQuestionsByQuizId(quizId)
            );

            table.setItems(data);
        });

        // Question Column
        TableColumn<String[], String> qCol = new TableColumn<>("Question");
        qCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue()[1])
        );
        qCol.setPrefWidth(450);

        // Action Column
        TableColumn<String[], String> actionCol = new TableColumn<>("Action");
        actionCol.setPrefWidth(200);
        actionCol.setCellFactory(col -> new TableCell<>() {

            Button editBtn = new Button("Edit");
            Button deleteBtn = new Button("Delete");

            {
                editBtn.setStyle("-fx-background-color:#2196F3; -fx-text-fill:white;");
                deleteBtn.setStyle("-fx-background-color:#f44336; -fx-text-fill:white;");

                // EDIT BUTTON
                editBtn.setOnAction(e -> {
                    String[] row = getTableView().getItems().get(getIndex());
                    int id = Integer.parseInt(row[0]);

                    Stage editStage = new Stage();
                    editStage.setTitle("Edit Question");

                    VBox vbox = new VBox(10);
                    vbox.setStyle("-fx-padding: 20;");
                    vbox.setAlignment(Pos.TOP_CENTER);

                    // Question TextArea
                    TextArea qField = new TextArea(row[1]);
                    qField.setWrapText(true);
                    qField.setPrefWidth(500);
                    qField.setPrefHeight(80);
                    qField.textProperty().addListener((obs, oldText, newText) -> {
                        qField.setPrefHeight(Math.max(80, qField.getText().split("\n").length * 24));
                    });

                    // Option TextAreas
                    TextArea aField = createAutoTextArea(row[2]);
                    TextArea bField = createAutoTextArea(row[3]);
                    TextArea cField = createAutoTextArea(row[4]);
                    TextArea dField = createAutoTextArea(row[5]);
                    TextArea correctField = createAutoTextArea(row[6]);

                    // Add fields to VBox with Labels
                    vbox.getChildren().addAll(
                            new Label("Question:"), qField,
                            new Label("Option A:"), aField,
                            new Label("Option B:"), bField,
                            new Label("Option C:"), cField,
                            new Label("Option D:"), dField,
                            new Label("Correct Option:"), correctField
                    );

                    // Update Button
                    Button updateBtn = new Button("Update");
                    updateBtn.setStyle("-fx-background-color:#4CAF50; -fx-text-fill:white; -fx-font-size:14px; -fx-background-radius:6;");
                    updateBtn.setOnAction(ev -> {
                        service.updateFullQuestion(
                                id,
                                qField.getText(),
                                aField.getText(),
                                bField.getText(),
                                cField.getText(),
                                dField.getText(),
                                correctField.getText()
                        );

                        // Update TableView
                        row[1] = qField.getText();
                        row[2] = aField.getText();
                        row[3] = bField.getText();
                        row[4] = cField.getText();
                        row[5] = dField.getText();
                        row[6] = correctField.getText();
                        table.refresh();
                        editStage.close();
                    });

                    HBox btnBox = new HBox(updateBtn);
                    btnBox.setAlignment(Pos.CENTER);
                    vbox.getChildren().add(btnBox);

                    // ScrollPane to auto-fit content
                    ScrollPane scroll = new ScrollPane(vbox);
                    scroll.setFitToWidth(true);
                    scroll.setFitToHeight(true);
                    scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

                    editStage.setScene(new Scene(scroll, 600, 500));
                    editStage.show();
                });

                // DELETE BUTTON
                deleteBtn.setOnAction(e -> {
                    String[] row = getTableView().getItems().get(getIndex());
                    int id = Integer.parseInt(row[0]);
                    service.deleteQuestion(id);
                    table.getItems().remove(row);
                });
            }

            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    HBox box = new HBox(15, editBtn, deleteBtn);
                    box.setAlignment(Pos.CENTER);
                    setGraphic(box);
                }
            }
        });

        table.getColumns().addAll(qCol, actionCol);
        table.setPrefHeight(400);

        VBox root = new VBox(15, folderCombo, table);
        root.setStyle("-fx-padding: 15;");

        stage.setScene(new Scene(root, 700, 500));
        stage.setTitle("Manage Quiz");
        stage.show();
    }

    // Helper method for auto-expanding TextAreas
    private TextArea createAutoTextArea(String text) {
        TextArea ta = new TextArea(text);
        ta.setWrapText(true);
        ta.setPrefWidth(400);
        ta.setPrefHeight(40);
        ta.textProperty().addListener((obs, oldText, newText) -> {
            ta.setPrefHeight(Math.max(40, ta.getText().split("\n").length * 24));
        });
        return ta;
    }

    public static void main(String[] args) {
        launch(args);
    }
}