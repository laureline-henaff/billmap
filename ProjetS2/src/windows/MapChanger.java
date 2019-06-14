package windows;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ListView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import main.Displayable;
import main.Map;
import nodes.MapNode;

import java.io.File;

/**
 * The MapChanger is a window that allows the user to load a map or create a new one.
 *
 * @author Yanis Buis
 */
public class MapChanger extends Stage implements Displayable {
    //Nodes
    private AnchorPane root;
    private Scene scene;
    private ListView<String> mapsList;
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
        root = new AnchorPane();
        scene = new Scene(root);
        setScene(scene);
        setResizable(false);
        setWidth(500);
        setHeight(500);
        initModality(Modality.APPLICATION_MODAL);

        setList();
        setButtons();
    }

    /**
     * Set the list of maps from the files stored in the maps/ directory
     */
    private void setList() {
        File mapsDir = new File("maps");
        File[] maps = mapsDir.listFiles();
        mapsList = new ListView<>();
        mapsList.setLayoutX(125);
        mapsList.setLayoutY(10);
        assert maps != null;
        for (File map : maps) {
            mapsList.getItems().add(map.getName());
        }
        root.getChildren().add(mapsList);
        mapsList.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            chosen = new File("maps/" + newValue);
        });
    }

    /**
     * Initialize the buttons of the window : Add Map, Ok, Cancel
     */
    private void setButtons() {
        ButtonBar buttonBar = new ButtonBar();
        buttonBar.setPrefWidth(500);
        
        //Create the button for add a map from an image and set its effect
        Button addMap = new Button(strings.getString("addMap..."));
        addMap.setPrefWidth(166);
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
        Button change = new Button("Ok");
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
        AnchorPane.setRightAnchor(buttonBar, 35.0);
        AnchorPane.setLeftAnchor(buttonBar, 14.0);
    }
}
