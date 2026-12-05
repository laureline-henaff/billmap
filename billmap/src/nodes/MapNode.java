package nodes;

import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Modality;
import main.Billboard;
import main.Displayable;
import main.Map;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Displays the image of a map and the billboards placed on it.
 * Moving and zooming the map is handled by {@link MapViewport}.
 */
public class MapNode extends Pane implements Displayable {
    private Image image;
    private ImageView imageView;
    private Map map;
    private ContextMenu contextMenu;
    private double menuX, menuY;
    private double pinScale = 1;
    private Runnable onChange;

    /**
     * Construct a map with a background image. To use when creating a new map, not when loading one
     *
     * @param map the <code>Map</code> to link to this map node
     */
    public MapNode(Map map) {
        this.map = map;
        File img = new File(map.getImagePath());
        //Verify that the image still exists
        if (img.exists())
            image = new Image("file:" + map.getImagePath());
        else {
            //Show an error message
            Alert alert = new Alert(Alert.AlertType.ERROR, "L'image de la carte n'existe plus !"); //TODO: translate
            alert.initModality(Modality.APPLICATION_MODAL);
            alert.setTitle("Erreur");
            alert.setHeaderText("Image introuvable");
            ButtonType delete = new ButtonType("Supprimer la carte");
            ButtonType ignore = new ButtonType("Ignorer");
            alert.getButtonTypes().setAll(delete, ignore);

            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent()) {
                if (result.get() == delete && map.getFile() != null)
                    map.getFile().delete();

            }

        }
        imageView = new ImageView(image);
        this.getChildren().add(imageView);

        initContextMenu();
        placeBillboards();
    }

    private void placeBillboards() {
        for (Billboard b : map.getBillboards()) {
            //Rentals may have started or ended since the map was saved
            b.updateDisponibilite();
            addCircle(b);
        }
    }

    private BillboardCircle addCircle(Billboard b) {
        BillboardCircle circle = new BillboardCircle(b);
        circle.setScaleX(pinScale);
        circle.setScaleY(pinScale);
        this.getChildren().add(circle);
        return circle;
    }

    public BillboardCircle addBillboard(Billboard b, double posX, double posY) {
        b.setPosX(posX);
        b.setPosY(posY);
        map.getBillboards().add(b);
        BillboardCircle circle = addCircle(b);
        fireChange();
        return circle;
    }

    public void removeBillboard(BillboardCircle circle) {
        getChildren().remove(circle);
        map.getBillboards().remove(circle.getBillboard());
        fireChange();
    }

    /**
     * @return the pins of all the billboards of this map
     */
    public List<BillboardCircle> getBillboardCircles() {
        List<BillboardCircle> circles = new ArrayList<>();
        for (Node n : getChildren()) {
            if (n instanceof BillboardCircle)
                circles.add((BillboardCircle) n);
        }
        return circles;
    }

    /**
     * @return the pin of a billboard, or null if it is not on this map
     */
    public BillboardCircle getCircle(Billboard billboard) {
        for (BillboardCircle circle : getBillboardCircles()) {
            if (circle.getBillboard() == billboard)
                return circle;
        }
        return null;
    }

    /**
     * Set the scale of the pins, so that they keep the same size on screen when the map is zoomed
     */
    void setPinScale(double pinScale) {
        this.pinScale = pinScale;
        for (BillboardCircle circle : getBillboardCircles()) {
            circle.setScaleX(pinScale);
            circle.setScaleY(pinScale);
        }
    }

    /**
     * @param onChange called when a billboard is added or removed
     */
    public void setOnChange(Runnable onChange) {
        this.onChange = onChange;
    }

    private void fireChange() {
        if (onChange != null)
            onChange.run();
    }

    private void initContextMenu() {
        contextMenu = new ContextMenu();
        MenuItem addBillboard = new MenuItem(strings.getString("addBillboardHere"));
        addBillboard.setOnAction(event -> {
            //Place the new billboard where the user right-clicked
            addBillboard(new Billboard(55, "lannion", 78), menuX, menuY);
        });
        contextMenu.getItems().addAll(addBillboard);
        this.setOnContextMenuRequested(event -> {
            //Coordinates in the map, whatever the zoom and the position of the map
            menuX = event.getX();
            menuY = event.getY();
            contextMenu.show(this, event.getScreenX(), event.getScreenY());
            event.consume();
        });
    }

    public void save() {
        try {
            FileOutputStream fos = new FileOutputStream(map.getFile());
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(map);
            oos.close();
        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Erreur lors de la sauvegarde."); //TODO: translate
            alert.show();
            e.printStackTrace();
        }
    }

    public void save(File file) {
        map.setFile(file);
        save();
    }

    public double width() {
        return (image == null) ? 0.0 : image.getWidth();
    }

    public double height() {
        return (image == null) ? 0.0 : image.getHeight();
    }

    public Map getMap() {
        return map;
    }
}
