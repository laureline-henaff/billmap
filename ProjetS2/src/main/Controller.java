package main;

import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.ScrollEvent;
import javafx.scene.layout.AnchorPane;

public class Controller {
    @FXML
    private AnchorPane anchorPane;

    @FXML
    private ImageView mapImage;

    /**
     * Variables used for the dragging of the map
     */
    private double mousePosX, mousePosY, mapPosX, mapPosY, startPosX, startPosY;

    /**
     * Context menu showing on right click
     */
    private ContextMenu rightClickMenu;

    @FXML
    private void initialize() {

        //Set image for the map
        Image map = new Image("file:res/drawable/mapEx.jpg");
        mapImage.setImage(map);

        //Detect start of drag
        anchorPane.setOnDragDetected(event -> {
            startPosX = event.getX();
            startPosY = event.getY();
            // Main.getMainScene().setCursor(Cursor.CLOSED_HAND);

            //Move the map
            anchorPane.setOnMouseDragged(mapDrag());
            event.consume();
        });

        //Initializing and populating the right click menu
        populateRightClickMenu();

        //Detect clicks
        anchorPane.setOnMouseClicked(event -> {
            rightClickMenu.hide();
            //Detect right clicks
            if (event.getButton() == MouseButton.SECONDARY) {
                System.out.println("Right click !");
                rightClickMenu.show(anchorPane, event.getScreenX(), event.getScreenY());
            }
            event.consume();
        });

        //Detect scrolling on map and zoom TODO: handle this
        anchorPane.setOnScroll(new EventHandler<ScrollEvent>() {
            @Override
            public void handle(ScrollEvent event) {

            }
        });


    }

    private void populateRightClickMenu() {
        rightClickMenu = new ContextMenu();
        MenuItem test = new MenuItem();
        test.setText("test");
        test.setOnAction(event -> System.out.println("test activé"));
        rightClickMenu.getItems().add(test);
    }

    private EventHandler<MouseEvent> mapDrag() {
        return event -> {
            mapPosX = mapImage.getX();
            mapPosY = mapImage.getY();
            mousePosX = event.getX();
            mousePosY = event.getY();


            if (mousePosX > startPosX) {
                mapImage.setX(mapPosX + (mousePosX - startPosX));

            } else {
                mapImage.setX(mapPosX + (mousePosX - startPosX));
            }

            if (mousePosY > startPosY) {
                mapImage.setY(mapPosY + (mousePosY - startPosY));
            } else {
                mapImage.setY(mapPosY + (mousePosY - startPosY));
            }
            startPosX = mousePosX;
            startPosY = mousePosY;

            event.consume();
        };
    }
}
