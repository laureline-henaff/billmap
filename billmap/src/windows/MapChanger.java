package windows;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.BorderPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import main.Displayable;
import main.Map;
import nodes.MapNode;
import nodes.Ui;

import java.io.File;

/**
 * The MapChanger is a window that allows the user to load a map or create a new one.
 *
 * @author Yanis Buis
 */
public class MapChanger extends Stage implements Displayable {
    //Nodes
    private BorderPane root;
    private Scene scene;
    private ListView<String> mapsList;
    private Button addMap, change, cancel;
    private MainStage ownerWindow;
    private MapNode firstMap;
    private MapNode newMap;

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
        getIcons().add(icon);
        setResizable(false);
        initModality(Modality.APPLICATION_MODAL);

        setList();
        setButtons();

        Label subtitle = new Label(strings.getString("changeMapHint"));
        root = Ui.dialog(strings.getString("changeMap"), subtitle, mapsList, addMap, Ui.spacer(), cancel, change);
        scene = new Scene(root, 520, 520);
        setScene(scene);
        Ui.style(scene);
    }

    /**
     * Set the list of maps from the files stored in the maps/ directory
     */
    private void setList() {
        File mapsDir = new File("maps");
        File[] maps = mapsDir.listFiles();
        mapsList = new ListView<>();
        mapsList.setPlaceholder(new Label("Aucune carte enregistrée pour l'instant."));
        if (maps != null) {
            for (File map : maps) {
                mapsList.getItems().add(map.getName());
            }
        }
        mapsList.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            chosen = new File("maps/" + newValue);
        });
    }

    /**
     * Initialize the buttons of the window : Add Map, Ok, Cancel
     */
    private void setButtons() {
        //Create the button for add a map from an image and set its effect
        addMap = new Button(strings.getString("addMap..."));
        addMap.setOnAction(event -> {
            explorer = new ImageExplorer();
            File chosen = explorer.showOpenDialog(this);
            if (chosen != null) {
                Map map = new Map(chosen.getAbsolutePath());
                MapNode mapNode = new MapNode(map);
                ownerWindow.setMapNode(mapNode);
            }
        });

        //Create the button for applying changes and set its effect
        change = new Button(strings.getString("open"));
        change.getStyleClass().add("primary");
        change.setDefaultButton(true);
        change.setOnAction(event -> {
            if (chosen != null) {
                Map map = Map.fromFile(chosen);

                assert map != null; //Map cannot be null as it comes from a saved file
                newMap = new MapNode(map);
                ownerWindow.setMapNode(newMap);
            }
            close();
        });
        cancel = new Button(strings.getString("cancel"));
        cancel.setCancelButton(true);
        cancel.setOnAction(event -> {
            ownerWindow.setMapNode(firstMap);
            close();
        });
    }
}
