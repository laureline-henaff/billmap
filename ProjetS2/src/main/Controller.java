package main;

import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.geometry.Rectangle2D;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class Controller {
    @FXML
    private AnchorPane anchorPane;

    @FXML
    private ImageView mapImage;

    @FXML
    private MenuBar menuBar;

    @FXML
    private Pane mapContainer;

    /**
     * Variables used for the dragging of the map
     */
    private double mousePosX, mousePosY, mapPosX, mapPosY, startPosX, startPosY, mapRight, mapLeft, mapTop, mapBottom;

    /**
     * Context menu showing on right click
     */
    private ContextMenu rightClickMenu;

    @FXML
    private void initialize() {

        //Get screen height and width
        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
        double screenWidth = screenBounds.getWidth();
        double screenHeight = screenBounds.getHeight();
        mapContainer.setPrefWidth(screenWidth + (screenWidth-mapImage.getFitWidth()*2));
        mapContainer.setPrefHeight(screenHeight + (screenHeight-mapImage.getFitHeight())*2);
        mapContainer.setLayoutX(screenWidth - (mapContainer.getWidth()/2));
        mapContainer.setLayoutY(screenHeight + (mapContainer.getHeight()/2));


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

    //TODO: fix the drag, the map teleports for some reason
    private EventHandler<MouseEvent> mapDrag() {
        return event -> {
            mapPosX = mapImage.getX();
            mapPosY = mapImage.getY();
            mousePosX = event.getX();
            mousePosY = event.getY();

            mapRight = mapPosX + mapImage.getFitWidth();
            mapBottom = mapPosY + mapImage.getFitHeight();


            //If goes to the right
            if (mousePosX > startPosX) {
                if (mapRight < anchorPane.getPrefWidth())
                    mapImage.setX(mapPosX + (mousePosX - startPosX));

            } else { //If goes to the left
                if (mapPosX > anchorPane.getLayoutX())
                    mapImage.setX(mapPosX + (mousePosX - startPosX));
            }

            //If goes to the top
            if (mousePosY > startPosY) {
                mapImage.setY(mapPosY + (mousePosY - startPosY));
            } else { //If goes to the bottom
                mapImage.setY(mapPosY + (mousePosY - startPosY));
            }
            startPosX = mousePosX;
            startPosY = mousePosY;

            event.consume();
        };
    }
}
