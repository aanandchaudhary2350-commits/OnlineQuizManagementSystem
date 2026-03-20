package view;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class BasePage extends VBox {

    public BasePage() {
        this.getChildren().add(createHeader());
        this.setSpacing(15);
    }

    protected HBox createHeader() {
        Label title = new Label("Online Quiz Management System");
        title.setStyle(
            "-fx-font-size: 24px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: white;"
        );
        HBox header = new HBox(title);
        header.setAlignment(Pos.CENTER);
        header.setStyle("-fx-background-color: #2c3e50; -fx-padding: 15px;");
        return header;
    }
}