package windows;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import main.Displayable;
import main.Map;
import nodes.BillboardMenu;
import nodes.MapNode;

import java.io.File;
import java.util.Optional;

public class MainStage extends Stage implements Displayable {
    private Scene scene;
    private AnchorPane root;
    private MapNode mapNode;
    private ContextMenu rightClickMenu;
    private MenuBar menuBar;
    private VBox actionsMenu;

    public MainStage() {
        root = new AnchorPane();
        this.setTitle(strings.getString("title"));
        scene = new Scene(root);
        this.setScene(scene);
        this.getIcons().add(icon);
        this.setMaximized(true);
        this.setMinHeight(600);
        this.setMinWidth(1000);

        setMenuBar();
        initMap();
        setActionsMenu();
        //Initializing and populating the right click menu
        populateRightClickMenu();

        //Detect clicks
        root.setOnMouseClicked(event -> {
            //Hide the menu in case it is already showed
            rightClickMenu.hide();

            //Delete the menu showing a billboard if there is one existing
            if (event.getTarget() instanceof MapNode || event.getTarget() instanceof ImageView) {
                for (Node n : root.getChildren()) {
                    if (n instanceof BillboardMenu) {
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
    }

    /**
     * Set the content of the menu bar of the top
     */
    private void setMenuBar() {
        menuBar = new MenuBar();
        Menu fileMenu = new Menu(strings.getString("file"));
        Menu editMenu = new Menu(strings.getString("edit"));
        editMenu.getItems().add(new MenuItem(strings.getString("delete")));
        menuBar.getMenus().addAll(fileMenu, editMenu);

        root.getChildren().add(menuBar);
        AnchorPane.setRightAnchor(menuBar, 0.0);
        AnchorPane.setLeftAnchor(menuBar, 0.0);
        AnchorPane.setTopAnchor(menuBar, 0.0);
    }

    /**
     * Initialize the mapNode
     */
    private void initMap() {
        File maps = new File("maps");
        File[] allMaps = maps.listFiles();
        if (allMaps != null && allMaps.length > 0) {
            Map map = Map.fromFile(allMaps[0]);
            MapNode mapNode = new MapNode(map);
            root.getChildren().add(mapNode);
            this.mapNode = mapNode;
            mapNode.setLayoutX(150);
            mapNode.setLayoutY(11);
        }
    }

    public void setMapNode(MapNode mapNode) {
        if (mapNode != null) {
            root.getChildren().remove(this.mapNode);
            this.mapNode = mapNode;
            root.getChildren().add(mapNode);
            mapNode.setLayoutX(150);
            mapNode.setLayoutY(11);
            mapNode.toBack();
        }

    }

    private void setActionsMenu() {
        actionsMenu = new VBox();
        Button listCli = new Button("Voir liste clients");
        Button listPan = new Button("Voir liste panneaux");
        Button searchPan = new Button("Rechercher panneau");
        Button ajouPan = new Button("Ajouter panneaux");
        Button enrCli = new Button("Enregistrer clients");
        Button chaMap = new Button("Changer map");
        chaMap.setOnAction(event -> {
            MapChanger mapChanger = new MapChanger(this);
            mapChanger.show();
        });
        actionsMenu.getChildren().addAll(listCli, listPan, searchPan, ajouPan, enrCli, chaMap);
        actionsMenu.setStyle("-fx-background-color: white");
        actionsMenu.setAlignment(Pos.TOP_CENTER);
        actionsMenu.setPrefWidth(150);

        root.getChildren().add(actionsMenu);
        AnchorPane.setTopAnchor(actionsMenu, 0.0);
        AnchorPane.setLeftAnchor(actionsMenu, 0.0);
        AnchorPane.setBottomAnchor(actionsMenu, 0.0);
    }

    private void populateRightClickMenu() {
        rightClickMenu = new ContextMenu();
        MenuItem test = new MenuItem();
        test.setText("test");
        test.setOnAction(event -> save());
        rightClickMenu.getItems().add(test);
    }

    public MapNode getMapNode() {
        return mapNode;
    }

    private void save() {
        //Check if it has already been saved, if it has just save it again
        if (mapNode.getMap().getFile() != null) {
            mapNode.save();
        } else { //Else ask for a name and save it
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle(strings.getString("save"));
            dialog.setContentText(strings.getString("whatNameMap"));
            Optional<String> result = dialog.showAndWait();
            result.ifPresent(name -> {
                File file = new File("maps/" + name + ".map");
                mapNode.save(file);
            });
        }
    }
}
