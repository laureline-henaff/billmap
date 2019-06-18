package windows;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import main.Displayable;
import main.Map;
import nodes.BillboardCircle;
import nodes.BillboardMenu;
import nodes.MapNode;

import java.io.File;
import java.util.Optional;

/**
 * main.Main window of the application. It contains the map that displays billboards, and the main controls of the app.
 *
 * @author Yanis Buis
 */
public class MainStage extends Stage implements Displayable {
    private Scene scene;
    private AnchorPane root;
    private MapNode mapNode;
    private MenuBar menuBar;
    private VBox actionsMenu;
    private final KeyCodeCombination SAVE = new KeyCodeCombination(KeyCode.S, KeyCombination.CONTROL_DOWN);
    private final KeyCodeCombination SAVE_AS = new KeyCodeCombination(KeyCode.S, KeyCombination.SHIFT_DOWN, KeyCombination.CONTROL_DOWN);

    private Button listCli, listPan, searchPan, enrCli, chaMap;

    /**
     * Constructor to instantiate a main.Main Stage
     */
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
        setActionsMenu();
        initMap();
        setShortcuts();

        //Detect clicks
        handleClicks();

        menuBar.toFront();
    }

    /**
     * Handle the clicks on the root Node
     */
    private void handleClicks() {
        root.setOnMouseClicked(event -> {

            //Delete the menu showing a billboard if there is one existing
            if (event.getTarget() instanceof BillboardCircle) {
                BillboardCircle circle = (BillboardCircle) event.getTarget();
                for (Node n : root.getChildren()) {
                    if (n instanceof BillboardMenu && n != circle.getMenu()) {
                        ((BillboardMenu) n).playHideAnim();
                    }
                }
            } else if (event.getTarget() instanceof MapNode || event.getTarget() instanceof ImageView) {
                for (Node n : root.getChildren()) {
                    if (n instanceof BillboardMenu) {
                        ((BillboardMenu) n).playHideAnim();
                    }
                }
            }
            event.consume();
        });
    }

    /**
     * Set the content of the menu bar of the top
     */
    private void setMenuBar() {
        menuBar = new MenuBar();
        Menu fileMenu = new Menu(strings.getString("file"));

        MenuItem save = new MenuItem(strings.getString("save"));
        save.setOnAction(event -> save());

        MenuItem saveAs = new MenuItem(strings.getString("saveAs"));
        saveAs.setOnAction(event -> saveAs());

        MenuItem close = new MenuItem(strings.getString("close"));
        close.setOnAction(event -> close());

        fileMenu.getItems().addAll(save, saveAs, close);

        menuBar.getMenus().add(fileMenu);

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

            MapNode mapNode;
            if (map != null) {
                mapNode = new MapNode(map);
                root.getChildren().add(mapNode);
                this.mapNode = mapNode;
                mapNode.setLayoutX(150);
                mapNode.setLayoutY(11);
                setTitle(strings.getString("title") + " - " + mapNode.getMap().getFile().getName());
                mapNode.toBack();
                disableMapButtons(false);
            } else {
                disableMapButtons(true);
            }
        } else {
            disableMapButtons(true);
        }
    }

    /**
     * Disable the buttons that need the Map to be functional
     *
     * @param b if we want to disable or not
     */
    private void disableMapButtons(boolean b) {
        enrCli.setDisable(b);
        listCli.setDisable(b);
        listPan.setDisable(b);
        searchPan.setDisable(b);
    }

    /**
     * Set the MapNode for this MainStage.
     *
     * @param mapNode the MapNode to set
     */
    public void setMapNode(MapNode mapNode) {
        if (mapNode != null) {
            root.getChildren().remove(this.mapNode);
            this.mapNode = mapNode;
            root.getChildren().add(mapNode);
            mapNode.setLayoutX(150);
            mapNode.setLayoutY(11);
            mapNode.toBack();

            disableMapButtons(false);


            if (mapNode.getMap().getFile() != null && mapNode.getMap().getFile().exists())
                setTitle(strings.getString("title") + " - " + mapNode.getMap().getFile().getName());
            else
                setTitle(strings.getString("title") + " - " + strings.getString("newMap"));
        } else {
            disableMapButtons(true);
        }

    }

    /**
     * Initialize the Actions Menu which proposes the main options of the application
     */
    private void setActionsMenu() {
        actionsMenu = new VBox();
        actionsMenu.setSpacing(20);
        actionsMenu.setPadding(new Insets(20));
        listCli = new Button(strings.getString("custList"));
        listCli.setPrefWidth(200);
        listCli.setOnAction(event -> {
            CustomerManagementStage customerManagementStage = new CustomerManagementStage(mapNode.getMap().getCustomers(), this);
            customerManagementStage.show();
        });
        listPan = new Button(strings.getString("bbList"));
        listPan.setPrefWidth(200);
        listPan.setOnAction(e -> {
            new BillboardListStage(mapNode.getMap().getBillboards()).show();
        });

        searchPan = new Button("Rechercher panneau");
        searchPan.setDisable(true);
        searchPan.setPrefWidth(200);
        enrCli = new Button(strings.getString("addCust"));
        enrCli.setPrefWidth(200);
        enrCli.setOnAction(event -> {
            new AddCustomerStage().show();
        });
        chaMap = new Button(strings.getString("changeMap"));
        chaMap.setPrefWidth(200);
        chaMap.setOnAction(event -> {
            MapChanger mapChanger = new MapChanger(this);
            mapChanger.show();
        });
        actionsMenu.getChildren().addAll(listCli, listPan, searchPan, enrCli, chaMap);
        actionsMenu.setStyle("-fx-background-color: white");
        actionsMenu.setAlignment(Pos.TOP_CENTER);
        actionsMenu.setPrefWidth(200);

        root.getChildren().add(actionsMenu);
        AnchorPane.setTopAnchor(actionsMenu, 25.0);
        AnchorPane.setLeftAnchor(actionsMenu, 0.0);
        AnchorPane.setBottomAnchor(actionsMenu, 0.0);
    }

    /**
     * Set all the shortcuts available on this scene
     */
    private void setShortcuts() {
        root.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            if (SAVE.match(event)) {
                save();
            } else if (SAVE_AS.match(event)) {
                saveAs();
            }
        });
    }

    /**
     * Get the MapNode displayed
     *
     * @return the MapNode displayed on this stage
     */
    public MapNode getMapNode() {
        return mapNode;
    }

    /**
     * Save the MapNode to the Map file if it exists, else save it to a new File
     */
    private void save() {
        //Check if it has already been saved, if it has just save it again
        if (mapNode.getMap().getFile() != null) {
            mapNode.save();
        } else { //Else ask for a name and save it
            saveAs();
        }
    }

    /**
     * Save the MapNode to a new File
     */
    private void saveAs() {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle(strings.getString("save"));
        dialog.setContentText(strings.getString("whatNameMap"));
        Optional<String> result = dialog.showAndWait();
        result.ifPresent(name -> {
            File file = new File("maps/" + name + ".map");
            mapNode.save(file);
            setTitle(strings.getString("title") + " - " + mapNode.getMap().getFile().getName());
        });
    }
}
