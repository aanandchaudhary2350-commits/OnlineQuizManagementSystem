package view;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AttemptQuizPage {

    public void start(Stage stage) {

        Label label = new Label("Quiz will display here");

        VBox layout = new VBox(label);

        stage.setScene(new Scene(layout, 400, 300));
        stage.show();
    }
}