package main;

import javafx.application.Application;
import javafx.stage.Stage;
import windows.MainStage;

import java.io.File;

/**
 * Pilot class of the application.
 */
public class Main extends Application {
    private static MainStage mainStage;

    @Override
    public void start(Stage primaryStage) {
        File mapsDir = new File("maps");
        if (!mapsDir.exists())
            mapsDir.mkdir();

        mainStage = new MainStage();
        mainStage.show();
    }

    public static void addClient(Customer customer) {
        mainStage.getMapNode().getMap().getCustomers().add(customer);
    }

    public static MainStage getMainStage() {
        return mainStage;
    }

    public static void setBbToAdd(Billboard bbToAdd) {
        mainStage.getMapNode().setBbToAdd(bbToAdd);
    }


    public static void main(String[] args) {
        launch();
    }
}
