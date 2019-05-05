package main;

import javafx.scene.Scene;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class MainStage extends Stage {
    private Scene scene;
    private AnchorPane root;
    private Map map;
    private ContextMenu rightClickMenu;
    private MenuBar menuBar;

    public MainStage() {
        root = new AnchorPane();
        this.setTitle("Gestion de panneaux publicitaires");
        scene = new Scene(root);
        this.setScene(scene);
        this.getIcons().add(new Image("file:res/drawable/icon.png"));
        this.setMaximized(true);
        this.setMinHeight(600);
        this.setMinWidth(1000);

        setMenuBar();
        initMap();
        //Initializing and populating the right click menu
        populateRightClickMenu();

        //Detect clicks
        root.setOnMouseClicked(event -> {
            //Hide the menu in case it is already showed
            rightClickMenu.hide();

            //Detect right clicks
            if (event.getButton() == MouseButton.SECONDARY) {
                rightClickMenu.show(root, event.getScreenX(), event.getScreenY());
            }
            event.consume();
        });

        //Detect scrolling on map and zoom TODO: handle this
        root.setOnScroll(event -> {
            double mapCenterX = map.getWidth() / 2;
            double mapCenterY = map.getHeight() / 2;
        });

        menuBar.toFront();
    }

    private void setMenuBar() {
        menuBar = new MenuBar();
        Menu fileMenu = new Menu("file");
        fileMenu.getItems().add(new MenuItem("Close"));
        Menu editMenu = new Menu("edit");
        editMenu.getItems().add(new MenuItem("Delete"));
        menuBar.getMenus().addAll(fileMenu, editMenu);

        root.getChildren().add(menuBar);
        AnchorPane.setRightAnchor(menuBar, 0.0);
        AnchorPane.setLeftAnchor(menuBar, 0.0);
        AnchorPane.setTopAnchor(menuBar, 0.0);
    }

    private void initMap() {
        //Set image for the map
        Image mapImage = new Image("file:res/drawable/mapEx.jpg");
        map = new Map(mapImage);
        root.getChildren().add(map);
    }

    private void populateRightClickMenu() {
        rightClickMenu = new ContextMenu();
        MenuItem test = new MenuItem();
        test.setText("test");
        test.setOnAction(event -> System.out.println("test activé"));
        rightClickMenu.getItems().add(test);
    }
}
