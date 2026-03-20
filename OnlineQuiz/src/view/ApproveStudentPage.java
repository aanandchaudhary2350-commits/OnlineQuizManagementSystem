package view;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import model.User;
import service.AdminService;

public class ApproveStudentPage extends Application {

    private AdminService adminService = new AdminService();

    @Override
    public void start(Stage stage) {

        TableView<User> table = new TableView<>();
        ObservableList<User> students = FXCollections.observableArrayList(adminService.getPendingStudents());
        table.setItems(students);

        // Full Name Column
        TableColumn<User, String> nameCol = new TableColumn<>("Full Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("fullname")); // must match getter in User

        // Email Column
        TableColumn<User, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email")); // must match getter in User

        // Action Column (Approve / Decline)
        TableColumn<User, Void> actionCol = new TableColumn<>("Action");

        actionCol.setCellFactory(col -> new TableCell<>() {
            private final Button approveBtn = new Button("Approve");
            private final Button declineBtn = new Button("Decline");
            private final HBox hbox = new HBox(10, approveBtn, declineBtn);

            {
                hbox.setAlignment(Pos.CENTER);

                approveBtn.setOnAction(e -> {
                    User user = getTableView().getItems().get(getIndex());
                    adminService.approveStudent(user.getId()); // updates DB
                    getTableView().getItems().remove(user);   // removes row from table
                });

                declineBtn.setOnAction(e -> {
                    User user = getTableView().getItems().get(getIndex());
                    adminService.declineStudent(user.getId()); // deletes from DB
                    getTableView().getItems().remove(user);   // removes row from table
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(hbox);
                }
            }
        });

        table.getColumns().addAll(nameCol, emailCol, actionCol);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        VBox root = new VBox(15, table);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-padding: 15; -fx-background-color: #f0f0f0;");

        Scene scene = new Scene(root, 700, 400);
        stage.setTitle("Approve Students");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}