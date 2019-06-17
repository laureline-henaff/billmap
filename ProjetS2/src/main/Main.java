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

    /**
     * Add a customer to the map currently displayed on the MainStage
     *
     * @param customer the Customer to add
     * @see Customer
     * @see MainStage
     */
    public static void addCustomer(Customer customer) {
        mainStage.getMapNode().getMap().getCustomers().add(customer);
    }

    /**
     * @return the Main stage of the application
     */
    public static MainStage getMainStage() {
        return mainStage;
    }

    /**
     * Set the billboard to add to the Map of the MainStage, after creating it with a AddBillboardStage
     *
     * @param bbToAdd the Billboard to set
     * @see Billboard
     */
    public static void setBbToAdd(Billboard bbToAdd) {
        mainStage.getMapNode().setBbToAdd(bbToAdd);
    }

    public static void main(String[] args) {
        launch();
    }
}
