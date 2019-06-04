package main;

import javafx.application.Application;
import javafx.stage.Stage;
import windows.MainStage;

import java.io.File;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        File mapsDir = new File("maps");
        if(!mapsDir.exists())
            mapsDir.mkdir();


        primaryStage = new MainStage();
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
