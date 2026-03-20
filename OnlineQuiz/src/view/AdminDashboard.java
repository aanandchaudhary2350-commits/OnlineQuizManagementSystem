package view;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AdminDashboard {

    public void start(Stage stage) {
    	
    	new ViewMarksPage().start(new Stage()); // shows all students
    	
    	// ===== Header from BasePage =====
        BasePage basePage = new BasePage();
        VBox root = new VBox(20); // spacing between header and content
        root.getChildren().add(basePage.createHeader());

        // ===== Dashboard Buttons =====
        Button approveStudentsBtn = new Button("Approve Students");
        Button createQuizBtn = new Button("Create Quiz");
        Button manageQuizBtn = new Button("Edit/Delete Quiz");
        Button viewMarksBtn = new Button("View Students Marks"); // NEW
        Button logoutBtn = new Button("Logout");

        // Set button width
        approveStudentsBtn.setPrefWidth(200);
        createQuizBtn.setPrefWidth(200);
        manageQuizBtn.setPrefWidth(200);
        viewMarksBtn.setPrefWidth(200); // NEW
        logoutBtn.setPrefWidth(200);

        VBox layout = new VBox(20, 
        	    approveStudentsBtn, 
        	    createQuizBtn, 
        	    manageQuizBtn,
        	    viewMarksBtn,   // 👈 ADD THIS
        	    logoutBtn
        	);        layout.setAlignment(Pos.CENTER);

        // Add contentBox below header
        root.getChildren().add(layout);
        root.setAlignment(Pos.TOP_CENTER);
        root.setStyle("-fx-padding: 15px;");
        
        // 🔹 Button Actions
        approveStudentsBtn.setOnAction(e -> {
            new ApproveStudentPage().start(new Stage());
        });

        createQuizBtn.setOnAction(e -> {
            new CreateQuizPage().start(new Stage());
        });

        manageQuizBtn.setOnAction(e -> {
            new ManageQuizPage().start(new Stage());
        });

        viewMarksBtn.setOnAction(e -> {
        	new ViewMarksPage().start(new Stage()); // NEW
        });

        logoutBtn.setOnAction(e -> {
            stage.close();
            new LoginPage().start(new Stage());
        });

        Scene scene = new Scene(root, 500, 500);
        stage.setTitle("Admin Dashboard");
        stage.setScene(scene);
        stage.show();
    }
}