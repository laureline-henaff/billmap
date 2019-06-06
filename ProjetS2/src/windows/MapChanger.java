package windows;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.FileChooser;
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
    private AnchorPane root;
    private Scene scene;
    private ListView<String> mapsList;
    private FileChooser explorer;
    private FileChooser.ExtensionFilter imageFilter = new FileChooser.ExtensionFilter("Image", "*.jpg", "*.jpeg", "*.png", "*.gif", "*.webm");
    private MainStage ownerWindow;
    private MapNode firstMap;
    private MapNode newMap;
    private File chosen;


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
        setExplorer();
    }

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
        });
    }

    private void setButtons() {
        Button addMap = new Button(strings.getString("addMap..."));
        addMap.setOnAction(event -> {
            File chosen = explorer.showOpenDialog(this);
            if (chosen != null) {
                Map map = new Map(chosen.getAbsolutePath());
                MapNode mapNode = new MapNode(map);
                ownerWindow.setMapNode(mapNode);
            }
        });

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
        root.getChildren().addAll(addMap, change, cancel);
        AnchorPane.setBottomAnchor(addMap, 0.0);
        AnchorPane.setRightAnchor(addMap, 0.0);
        AnchorPane.setBottomAnchor(change, 0.0);
        AnchorPane.setRightAnchor(change, 80.0);
        AnchorPane.setBottomAnchor(cancel, 0.0);
        AnchorPane.setRightAnchor(cancel, 120.0);
    }

    private void setExplorer() {
        explorer = new FileChooser();
        explorer.getExtensionFilters().add(imageFilter);
        show();
    }
}
