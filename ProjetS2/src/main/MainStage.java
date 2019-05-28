package main;

import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import nodes.BillboardMenu;
import nodes.Map;

import java.util.function.Predicate;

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

            //Delete the menu showing a billboard if there is one existing
            if (event.getTarget() instanceof Map || event.getTarget() instanceof ImageView) {
                for (Node n : root.getChildren()) {
                    if(n instanceof BillboardMenu) {
                        ((BillboardMenu) n).playHideAnim();
                        //root.getChildren().remove(n);
                    }
                }
            }

            //Detect right clicks
            if (event.getButton() == MouseButton.SECONDARY) {
                rightClickMenu.show(root, event.getScreenX(), event.getScreenY());
            }
            event.consume();
        });

        menuBar.toFront();
        Billboard b = new Billboard(50);
        b.setAvailable(1);
        map.addBillboard(b);
    }

    /**
     * Set the content of the menu bar of the top
     */
    private void setMenuBar() {
        menuBar = new MenuBar();
        Menu fileMenu = new Menu("File");
        fileMenu.getItems().add(new MenuItem("Close"));
        Menu editMenu = new Menu("Edit");
        editMenu.getItems().add(new MenuItem("Delete"));
        menuBar.getMenus().addAll(fileMenu, editMenu);

        root.getChildren().add(menuBar);
        AnchorPane.setRightAnchor(menuBar, 0.0);
        AnchorPane.setLeftAnchor(menuBar, 0.0);
        AnchorPane.setTopAnchor(menuBar, 0.0);
    }

    /**
     * Initialize the map
     */
    private void initMap() {
        //Set image for the map
        Image mapImage = new Image("file:res/drawable/mapEx.png");
        map = new Map(mapImage);
        root.getChildren().add(map);
        map.setLayoutY(11);
    }

    private void populateRightClickMenu() {
        rightClickMenu = new ContextMenu();
        MenuItem test = new MenuItem();
        test.setText("test");
        test.setOnAction(event -> System.out.println("test activé"));
        rightClickMenu.getItems().add(test);
    }
}
