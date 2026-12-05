package windows;

import javafx.geometry.Insets;
import javafx.geometry.Point2D;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.*;
import javafx.scene.shape.Circle;
import javafx.scene.shape.SVGPath;
import javafx.stage.Stage;
import main.Billboard;
import main.Displayable;
import main.Map;
import nodes.*;

import java.io.File;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Optional;
import java.util.Set;

/**
 * Main window of the application. It contains the map that displays billboards, and the main controls of the app.
 *
 * @author Yanis Buis
 */
public class MainStage extends Stage implements Displayable {
    private Scene scene;
    private BorderPane root;
    private MapNode mapNode;
    private MapViewport viewport;
    private BillboardMenu details;
    private BillboardCircle selected;

    //Controls updated when the map changes
    private Label mapNameLbl;
    private Label billboardsCount;
    private TextField searchField;
    private final java.util.Map<String, ToggleButton> statusChips = new LinkedHashMap<>();
    private final java.util.Map<String, Label> statusCounts = new LinkedHashMap<>();
    private VBox emptyMap;

    private final KeyCodeCombination SAVE = new KeyCodeCombination(KeyCode.S, KeyCombination.CONTROL_DOWN);
    private final KeyCodeCombination SAVE_AS = new KeyCodeCombination(KeyCode.S, KeyCombination.SHIFT_DOWN, KeyCombination.CONTROL_DOWN);

    public MainStage() {
        root = new BorderPane();
        this.setTitle(strings.getString("title"));
        scene = new Scene(root, 1280, 800);
        Ui.style(scene);
        this.setScene(scene);
        this.getIcons().add(icon);
        this.setMaximized(true);
        this.setMinHeight(600);
        this.setMinWidth(1000);

        setHeader();
        setSidebar();
        setMapArea();
        details = new BillboardMenu();
        root.setRight(details);
        setShortcuts();

        initMap();
    }

    /**
     * Bar on the top: logo, current map, search and main actions
     */
    private void setHeader() {
        SVGPath logoIcon = new SVGPath();
        logoIcon.setContent(Ui.ICON_PIN);
        logoIcon.getStyleClass().add("logo-icon");
        StackPane logoBox = new StackPane(logoIcon);
        logoBox.getStyleClass().add("logo-box");
        Label logoText = new Label(strings.getString("title"));
        logoText.getStyleClass().add("logo-text");
        HBox logo = new HBox(10, logoBox, logoText);
        logo.setAlignment(Pos.CENTER_LEFT);
        logo.setMinWidth(Region.USE_PREF_SIZE);

        //Button showing the current map, to change it
        Label mapLbl = new Label(strings.getString("map"));
        mapLbl.getStyleClass().add("muted");
        mapNameLbl = new Label(strings.getString("newMap"));
        mapNameLbl.setStyle("-fx-font-weight: bold");
        HBox mapPickerContent = new HBox(8, mapLbl, mapNameLbl, Ui.icon(Ui.ICON_CHEVRON));
        mapPickerContent.setAlignment(Pos.CENTER_LEFT);
        Button mapPicker = new Button();
        mapPicker.setGraphic(mapPickerContent);
        mapPicker.getStyleClass().add("map-picker");
        mapPicker.setMinWidth(Region.USE_PREF_SIZE);
        mapPicker.setOnAction(event -> new MapChanger(this).show());

        //Search a billboard by reference, address or client
        SVGPath searchIcon = Ui.icon(Ui.ICON_SEARCH);
        searchIcon.getStyleClass().add("muted-icon");
        searchIcon.setScaleX(0.75);
        searchIcon.setScaleY(0.75);
        searchField = new TextField();
        searchField.setPromptText(strings.getString("search"));
        HBox.setHgrow(searchField, Priority.ALWAYS);
        searchField.textProperty().addListener((obs, oldValue, newValue) -> applyFilters());
        HBox search = new HBox(searchIcon, searchField);
        search.getStyleClass().add("search-box");
        search.setMaxWidth(520);
        HBox.setHgrow(search, Priority.ALWAYS);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.SOMETIMES);

        Button newBillboard = new Button(strings.getString("newBillboard"));
        newBillboard.setMinWidth(Region.USE_PREF_SIZE);
        newBillboard.setOnAction(event -> addBillboardAtCenter());
        Button save = new Button(strings.getString("save"));
        save.getStyleClass().add("primary");
        save.setMinWidth(Region.USE_PREF_SIZE);
        save.setOnAction(event -> save());

        HBox header = new HBox(logo, mapPicker, search, spacer, newBillboard, save);
        header.getStyleClass().add("header");
        root.setTop(header);
    }

    /**
     * Menu on the left
     */
    private void setSidebar() {
        Button mapItem = navItem(Ui.ICON_MAP, strings.getString("map"), null);
        mapItem.getStyleClass().add("active");

        billboardsCount = new Label("0");
        billboardsCount.getStyleClass().add("nav-count");
        Button billboardsItem = navItem(Ui.ICON_BILLBOARD, strings.getString("billboards"), billboardsCount);
        billboardsItem.setOnAction(event -> new BillboardListStage(
                mapNode != null ? mapNode.getMap().getBillboards() : new java.util.ArrayList<>()).show());

        Button clientsItem = navItem(Ui.ICON_CLIENTS, strings.getString("clients"), null);
        clientsItem.setOnAction(event -> {
            if (mapNode != null)
                new ClientManagementStage(mapNode.getMap().getClients(), this).show();
        });

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Label shortcuts = new Label(strings.getString("shortcuts").toUpperCase());
        shortcuts.getStyleClass().add("section-label");
        shortcuts.setPadding(new Insets(0, 12, 6, 12));
        Button addClient = linkItem(strings.getString("addClient"));
        addClient.setOnAction(event -> {
            if (mapNode != null)
                new AddClientStage().show();
        });
        Button changeMap = linkItem(strings.getString("changeMap"));
        changeMap.setOnAction(event -> new MapChanger(this).show());
        VBox footer = new VBox(shortcuts, addClient, changeMap);
        footer.getStyleClass().add("sidebar-footer");

        VBox sidebar = new VBox(mapItem, billboardsItem, clientsItem, spacer, footer);
        sidebar.getStyleClass().add("sidebar");
        sidebar.setMinWidth(Region.USE_PREF_SIZE);
        root.setLeft(sidebar);
    }

    private static Button navItem(String iconPath, String text, Label trailing) {
        Label label = new Label(text);
        HBox content = new HBox(10, Ui.icon(iconPath), label);
        content.setAlignment(Pos.CENTER_LEFT);
        if (trailing != null) {
            Region spacer = new Region();
            HBox.setHgrow(spacer, Priority.ALWAYS);
            content.getChildren().addAll(spacer, trailing);
        }
        Button item = new Button();
        item.setGraphic(content);
        item.getStyleClass().add("nav-item");
        item.setMaxWidth(Double.MAX_VALUE);
        content.prefWidthProperty().bind(item.widthProperty().subtract(24));
        return item;
    }

    private static Button linkItem(String text) {
        Button item = new Button(text);
        item.getStyleClass().add("link-item");
        item.setMaxWidth(Double.MAX_VALUE);
        return item;
    }

    /**
     * Center of the window: the map with its legend, zoom buttons and hint
     */
    private void setMapArea() {
        viewport = new MapViewport();
        viewport.setOnBackgroundClick(this::clearSelection);

        //Legend, which also filters the billboards by status
        HBox legend = new HBox();
        legend.getStyleClass().add("floating-card");
        legend.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        String[][] statuses = {{"dispo", "available", "#1D4ED8"}, {"bientot", "soonAvailable", "#F5B83D"}, {"loue", "rented", "#3A4250"}};
        for (String[] status : statuses) {
            Circle dot = new Circle(5);
            dot.setStyle("-fx-fill: " + status[2]);
            Label count = new Label("0");
            count.getStyleClass().add("chip-count");
            HBox chipContent = new HBox(8, dot, new Label(strings.getString(status[1])), count);
            chipContent.setAlignment(Pos.CENTER_LEFT);
            ToggleButton chip = new ToggleButton();
            chip.setGraphic(chipContent);
            chip.getStyleClass().add("chip");
            chip.setSelected(true);
            chip.selectedProperty().addListener((obs, oldValue, shown) -> {
                chip.getStyleClass().remove("off");
                if (!shown)
                    chip.getStyleClass().add("off");
                applyFilters();
            });
            legend.getChildren().add(chip);
            statusChips.put(status[0], chip);
            statusCounts.put(status[0], count);
        }
        StackPane.setAlignment(legend, Pos.TOP_LEFT);
        StackPane.setMargin(legend, new Insets(14));

        //Zoom buttons
        Button zoomIn = new Button("+");
        zoomIn.getStyleClass().add("zoom-button");
        zoomIn.setTooltip(new Tooltip(strings.getString("zoomIn")));
        zoomIn.setOnAction(event -> viewport.zoomIn());
        Button zoomOut = new Button("−");
        zoomOut.getStyleClass().add("zoom-button");
        zoomOut.setTooltip(new Tooltip(strings.getString("zoomOut")));
        zoomOut.setOnAction(event -> viewport.zoomOut());
        Region separator = new Region();
        separator.getStyleClass().add("zoom-separator");
        VBox zoom = new VBox(zoomIn, separator, zoomOut);
        zoom.getStyleClass().add("zoom-card");
        zoom.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);
        StackPane.setAlignment(zoom, Pos.BOTTOM_RIGHT);
        StackPane.setMargin(zoom, new Insets(14));

        Label hint = new Label(strings.getString("rightClickHint"));
        hint.getStyleClass().add("hint");
        hint.setMouseTransparent(true);
        StackPane.setAlignment(hint, Pos.BOTTOM_LEFT);
        StackPane.setMargin(hint, new Insets(14));

        //Shown when there is no map
        Label emptyTitle = new Label(strings.getString("noMap"));
        emptyTitle.getStyleClass().add("empty-title");
        Button openMap = new Button(strings.getString("changeMap"));
        openMap.getStyleClass().add("primary");
        openMap.setOnAction(event -> new MapChanger(this).show());
        emptyMap = new VBox(12, emptyTitle, openMap);
        emptyMap.setAlignment(Pos.CENTER);
        emptyMap.setMaxSize(Region.USE_PREF_SIZE, Region.USE_PREF_SIZE);

        StackPane frame = new StackPane(viewport, emptyMap, legend, zoom, hint);
        frame.getStyleClass().add("map-frame");
        frame.setMinSize(0, 0);

        StackPane area = new StackPane(frame);
        area.getStyleClass().add("map-area");
        area.setMinSize(0, 0);
        root.setCenter(area);
    }

    /**
     * Initialize the mapNode
     */
    private void initMap() {
        File maps = new File("maps");
        File[] allMaps = maps.listFiles();
        if (allMaps != null && allMaps.length > 0) {
            Map map = Map.fromFile(allMaps[0]);
            if (map != null) {
                setMapNode(new MapNode(map));
                return;
            }
        }
        refresh();
    }

    public void setMapNode(MapNode mapNode) {
        if (mapNode != null) {
            this.mapNode = mapNode;
            mapNode.setOnChange(this::refresh);
            viewport.setContent(mapNode);
            clearSelection();
            refresh();
        }
    }

    public MapNode getMapNode() {
        return mapNode;
    }

    /**
     * Show a billboard in the panel on the right
     *
     * @param circle the pin of the billboard
     */
    public void selectBillboard(BillboardCircle circle) {
        if (selected != null)
            selected.setSelected(false);
        selected = circle;
        circle.setSelected(true);
        details.setBillboard(circle.getBillboard());
    }

    /**
     * Update the pin, the counters and the details panel after the rental of a billboard changed
     */
    public void billboardUpdated(Billboard billboard) {
        if (mapNode == null)
            return;
        BillboardCircle circle = mapNode.getCircle(billboard);
        if (circle != null)
            circle.updateStatus();
        refresh();
        if (selected != null && selected.getBillboard() == billboard)
            details.setBillboard(billboard);
    }

    public void clearSelection() {
        if (selected != null)
            selected.setSelected(false);
        selected = null;
        details.setBillboard(null);
    }

    /**
     * Update the title, the counters and the filters after the map or its billboards changed
     */
    private void refresh() {
        emptyMap.setVisible(mapNode == null);

        String mapName = strings.getString("newMap");
        if (mapNode != null && mapNode.getMap().getFile() != null && mapNode.getMap().getFile().exists())
            mapName = mapNode.getMap().getFile().getName().replaceFirst("\\.map$", "");
        mapNameLbl.setText(mapName);
        setTitle(mapNode == null ? strings.getString("title") : strings.getString("title") + " - " + mapName);

        int total = 0;
        java.util.Map<String, Integer> counts = new LinkedHashMap<>();
        if (mapNode != null) {
            for (BillboardCircle circle : mapNode.getBillboardCircles()) {
                counts.merge(circle.getStatus(), 1, Integer::sum);
                total++;
            }
            //The selected billboard may have been deleted
            if (selected != null && !mapNode.getBillboardCircles().contains(selected))
                clearSelection();
        }
        billboardsCount.setText(String.valueOf(total));
        for (String status : statusCounts.keySet()) {
            statusCounts.get(status).setText(String.valueOf(counts.getOrDefault(status, 0)));
        }
        applyFilters();
    }

    /**
     * Hide the billboards whose status is unchecked in the legend or that do not match the search
     */
    private void applyFilters() {
        if (mapNode == null)
            return;
        Set<String> hidden = new HashSet<>();
        for (String status : statusChips.keySet()) {
            if (!statusChips.get(status).isSelected())
                hidden.add(status);
        }
        String query = searchField.getText() == null ? "" : searchField.getText().trim().toLowerCase();
        for (BillboardCircle circle : mapNode.getBillboardCircles()) {
            Billboard b = circle.getBillboard();
            boolean matches = query.isEmpty()
                    || String.valueOf(b.getReferencePanneau()).equals(query)
                    || (b.getAdresse() != null && b.getAdresse().toLowerCase().contains(query))
                    || (b.getClient() != null && b.getClient().getName() != null && b.getClient().getName().toLowerCase().contains(query));
            circle.setVisible(!hidden.contains(circle.getStatus()) && matches);
        }
    }

    /**
     * Add a billboard at the center of the visible part of the map and select it
     */
    private void addBillboardAtCenter() {
        if (mapNode == null)
            return;
        Point2D center = viewport.visibleCenter();
        BillboardCircle circle = mapNode.addBillboard(new Billboard(55, "lannion", 78), center.getX(), center.getY());
        selectBillboard(circle);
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

    private void save() {
        if (mapNode == null)
            return;
        //Check if it has already been saved, if it has just save it again
        if (mapNode.getMap().getFile() != null) {
            mapNode.save();
        } else { //Else ask for a name and save it
            saveAs();
        }
    }

    private void saveAs() {
        if (mapNode == null)
            return;
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle(strings.getString("save"));
        dialog.setContentText(strings.getString("whatNameMap"));
        Optional<String> result = dialog.showAndWait();
        result.ifPresent(name -> {
            File file = new File("maps/" + name + ".map");
            mapNode.save(file);
            refresh();
        });
    }
}
