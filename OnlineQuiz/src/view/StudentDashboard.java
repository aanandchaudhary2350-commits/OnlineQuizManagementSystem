package view;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import service.StudentService;
 
import java.util.List;

public class StudentDashboard extends Application {

    private StudentService service = new StudentService();
    private int studentId; // Must be set before showing dashboard

    private TableView<String[]> table = new TableView<>();
    private ComboBox<String> quizCombo = new ComboBox<>();

    // Setter for studentId before showing
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    @Override
    public void start(Stage stage) {

        // ===== HEADER =====
        VBox root = new VBox(15);
        root.getChildren().add(new BasePage().createHeader());

        // ===== TITLE =====
        Label title = new Label("Student Dashboard");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        // ===== BUTTONS =====
        Button viewMyMarksBtn = new Button("View My Marks");
        viewMyMarksBtn.setPrefWidth(200);

        Button logoutBtn = new Button("Logout");
        logoutBtn.setPrefWidth(200);
        logoutBtn.setStyle("-fx-background-color:#f44336; -fx-text-fill:white;");

        // 🔐 View My Marks Action (using unified ViewMarksPage)
        viewMyMarksBtn.setOnAction(e -> {
            try {
                new ViewMarksPage(studentId).start(new Stage());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // Logout
        logoutBtn.setOnAction(e -> {
            stage.close();
            try {
                new LoginPage().start(new Stage());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // ===== QUIZ SECTION =====
        List<String[]> quizzes = service.getAllQuizzes();
        ObservableList<String> quizOptions = FXCollections.observableArrayList();
        for (String[] q : quizzes) quizOptions.add(q[1]);

        quizCombo.setItems(quizOptions);
        if (!quizOptions.isEmpty()) quizCombo.getSelectionModel().select(0);

        Button attemptBtn = new Button("Attempt Quiz");
        attemptBtn.setStyle("-fx-background-color:#4CAF50; -fx-text-fill:white;");
        attemptBtn.setOnAction(e -> attemptQuiz());

        HBox quizBox = new HBox(10, new Label("Select Quiz:"), quizCombo, attemptBtn);
        quizBox.setAlignment(Pos.CENTER);

        // ===== TABLE =====
        TableColumn<String[], String> quizCol = new TableColumn<>("Quiz");
        quizCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue()[0]));

        TableColumn<String[], String> scoreCol = new TableColumn<>("Score");
        scoreCol.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(data.getValue()[1]));

        table.getColumns().addAll(quizCol, scoreCol);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        // ===== MAIN CONTENT =====
        VBox content = new VBox(15,
                title,
                quizBox,
                viewMyMarksBtn,
                table,
                logoutBtn
        );

        content.setAlignment(Pos.CENTER);
        content.setStyle("-fx-padding: 15px;");

        root.getChildren().add(content);

        // ===== SCENE =====
        stage.setTitle("Student Dashboard");
        stage.setScene(new Scene(root, 700, 500));
        stage.show();

        // Load results
        refreshResults();
    }

    // ===== QUIZ LOGIC =====
    private void attemptQuiz() {
        String selectedQuiz = quizCombo.getValue();
        if (selectedQuiz == null) return;

        int quizId = service.getQuizIdByFolder(selectedQuiz);
        List<String[]> questions = service.getQuestionsByQuizId(quizId);

        Stage quizStage = new Stage();
        quizStage.setTitle("Attempt Quiz: " + selectedQuiz);

        VBox quizBox = new VBox(10);
        quizBox.setStyle("-fx-padding: 20px;");

        ToggleGroup[] groups = new ToggleGroup[questions.size()];

        for (int i = 0; i < questions.size(); i++) {
            String[] q = questions.get(i);

            Label qLabel = new Label((i + 1) + ". " + q[1]);
            groups[i] = new ToggleGroup();

            RadioButton r1 = new RadioButton(q[2]);
            RadioButton r2 = new RadioButton(q[3]);
            RadioButton r3 = new RadioButton(q[4]);
            RadioButton r4 = new RadioButton(q[5]);

            r1.setToggleGroup(groups[i]);
            r2.setToggleGroup(groups[i]);
            r3.setToggleGroup(groups[i]);
            r4.setToggleGroup(groups[i]);

            VBox qBox = new VBox(5, qLabel, r1, r2, r3, r4);
            quizBox.getChildren().add(qBox);
        }

        Button submitBtn = new Button("Submit");
        submitBtn.setOnAction(e -> {
            int score = 0;
            for (int i = 0; i < questions.size(); i++) {
                Toggle selected = groups[i].getSelectedToggle();
                if (selected != null) {
                    RadioButton sel = (RadioButton) selected;
                    if (sel.getText().equals(questions.get(i)[6])) {
                        score++;
                    }
                }
            }
            service.saveResult(studentId, quizId, score);
            quizStage.close();
            refreshResults();
        });

        quizBox.getChildren().add(submitBtn);
        quizStage.setScene(new Scene(new ScrollPane(quizBox), 500, 400));
        quizStage.show();
    }

    // ===== LOAD RESULTS =====
    private void refreshResults() {
        List<String[]> results = service.getStudentResults(studentId);
        table.setItems(FXCollections.observableArrayList(results));
    }
}