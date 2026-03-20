package application;

import javafx.application.Application;
import javafx.stage.Stage;
import view.LoginPage;

public class Main {
    public static void main(String[] args) {
        // Launch JavaFX application
        Application.launch(LoginPage.class, args);
    }
}