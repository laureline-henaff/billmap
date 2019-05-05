package main;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage = new MainStage();
        primaryStage.show();
    }

    public static void main(String[] args) {
        Application.launch();
    }
}
