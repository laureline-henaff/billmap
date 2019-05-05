package main;

import javafx.fxml.FXML;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.AnchorPane;

public class Controller {
    @FXML
    private AnchorPane anchorPane;

    @FXML
    private MenuBar menuBar;

    /**
     * Context menu showing on right click
     */
    private ContextMenu rightClickMenu;

    private Map map;

    @FXML
    private void initialize() {

        //Set image for the map
        Image mapImage = new Image("file:res/drawable/mapEx.jpg");
        map = new Map(mapImage);
        anchorPane.getChildren().add(map);

        menuBar.toFront();

        //Initializing and populating the right click menu
        populateRightClickMenu();

        //Detect clicks
        anchorPane.setOnMouseClicked(event -> {
            //Hide the menu in case it is already showed
            rightClickMenu.hide();

            //Detect right clicks
            if (event.getButton() == MouseButton.SECONDARY) {
                rightClickMenu.show(anchorPane, event.getScreenX(), event.getScreenY());
            }
            event.consume();
        });

        //Detect scrolling on map and zoom TODO: handle this
        anchorPane.setOnScroll(event -> {
            double mapCenterX = map.getWidth() / 2;
            double mapCenterY = map.getHeight() / 2;
        });


    }

    private void populateRightClickMenu() {
        rightClickMenu = new ContextMenu();
        MenuItem test = new MenuItem();
        test.setText("test");
        test.setOnAction(event -> System.out.println("test activé"));
        rightClickMenu.getItems().add(test);
    }
}
