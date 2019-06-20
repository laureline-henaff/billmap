package windows;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import main.Map;
import nodes.MapNode;

import java.io.File;

/**
 * The MapChanger is a window that allows the user to load a map or create a new one.
 *
 * @author Yanis Buis
 */
public class MapChanger extends BaseStage {
    //Nodes
    private AnchorPane root;
    private Scene scene;
    private ListView<String> mapsList;
    private MainStage ownerWindow;
    private ContextMenu contextMenu;
    private MapNode firstMap;
    private MapNode newMap;
    private Button change;

    //Windows
    private ImageExplorer explorer;

    //Data
    private File chosen;

    /**
     * Constructor for the Map Changer Window.
     *
     * @param ownerWindow the window from where this was called
     */
    public MapChanger(MainStage ownerWindow) {
        this.ownerWindow = ownerWindow;
        firstMap = ownerWindow.getMapNode();
        newMap = null;
        setTitle(strings.getString("changeMap"));
        root = new AnchorPane();
        scene = new Scene(root);
        setScene(scene);
        setResizable(false);
        setWidth(500);
        setHeight(500);
        initModality(Modality.APPLICATION_MODAL);

        setList();
        setButtons();
        initContextMenu();
    }

    /**
     * Set the list of maps from the files stored in the maps/ directory
     */
    private void setList() {
        File mapsDir = new File("maps");
        File[] maps = mapsDir.listFiles();
        mapsList = new ListView<>();

        assert maps != null;
        for (File map : maps) {
            mapsList.getItems().add(map.getName());
        }
        root.getChildren().add(mapsList);

        mapsList.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            chosen = new File("maps/" + newValue);
            if (mapsList.getSelectionModel().getSelectedIndex() != -1)
                change.setDisable(false);
            else
                change.setDisable(true);
        });
    }

    /**
     * Initialize the buttons of the window : Add Map, Ok, Cancel
     */
    private void setButtons() {
        ButtonBar buttonBar = new ButtonBar();

        //Create the button for add a map from an image and set its effect
        Button addMap = new Button(strings.getString("addMap..."));
        addMap.setOnAction(event -> {
            explorer = new ImageExplorer();
            File chosen = explorer.showOpenDialog(this);
            if (chosen != null) {
                Map map = new Map(chosen.getAbsolutePath());
                MapNode mapNode = new MapNode(map);
                ownerWindow.setMapNode(mapNode);
                change.setDisable(false);
                close();
            }
        });

        //Create the button for applying changes and set its effect
        change = new Button("Ok");
        change.setDisable(true);

        change.setOnAction(event -> {
            if (chosen != null) {
                Map map = Map.fromFile(chosen);

                assert map != null; //Map cannot be null as it comes from a saved file
                newMap = new MapNode(map);
                ownerWindow.setMapNode(newMap);
            }
            close();
        });

        Button cancel = new Button(strings.getString("cancel"));
        cancel.setOnAction(event -> {
            ownerWindow.setMapNode(firstMap);
            close();
        });

        buttonBar.getButtons().addAll(addMap, change, cancel);
        buttonBar.setButtonMinWidth(100);

        root.getChildren().add(buttonBar);
        AnchorPane.setBottomAnchor(buttonBar, 10.0);
        AnchorPane.setRightAnchor(buttonBar, 10.0);
    }

    /**
     * Initialize the context menu of the ListView. Used to delete a Map.
     */
    private void initContextMenu() {
        contextMenu = new ContextMenu();
        MenuItem delMap = new MenuItem(strings.getString("delete"));
        delMap.setOnAction(event -> {
            //Delete the selected map if there is one
            if (mapsList.getSelectionModel().getSelectedIndex() != -1) {
                File map = new File("maps/" + mapsList.getSelectionModel().getSelectedItem());
                if (map.delete())
                    update();
            }
        });

        contextMenu.getItems().addAll(delMap);

        mapsList.setContextMenu(contextMenu);
    }

    /**
     * Update the list, used after deleting a Map for example.
     */
    private void update() {
        File mapsDir = new File("maps");
        mapsList.getItems().removeAll(mapsList.getItems());
        File[] maps = mapsDir.listFiles();

        if (maps != null) {
            for (File map : maps) {
                mapsList.getItems().add(map.getName());
            }
        }
    }
}
