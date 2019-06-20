package nodes;

import javafx.geometry.Rectangle2D;
import javafx.scene.Cursor;
import javafx.scene.ImageCursor;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Modality;
import javafx.stage.Screen;
import main.Billboard;
import main.Customer;
import main.Displayable;
import main.Map;
import windows.AddBillboardStage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Optional;

/**
 * Visual representation of a Map
 *
 * @author Yanis Buis
 * @see Map
 */
public class MapNode extends Pane implements Displayable {
    private double startPosX, startPosY, offsetX, offsetY = 0;
    private Image image;
    private ImageView imageView;
    private double screenWidth, screenHeight;
    private Map map;
    private ContextMenu contextMenu;
    private Billboard bbToAdd;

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
            Alert alert = new Alert(Alert.AlertType.ERROR, strings.getString("imgNotExisting"));
            alert.initModality(Modality.APPLICATION_MODAL);
            alert.setTitle(strings.getString("error"));
            alert.setHeaderText(strings.getString("imgNotFound"));
            ButtonType delete = new ButtonType(strings.getString("deleteMap"));
            ButtonType ignore = new ButtonType(strings.getString("ignore"));
            alert.getButtonTypes().setAll(delete, ignore);

            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent()) {
                if (result.get() == delete)
                    map.getFile().delete();

            }

        }
        imageView = new ImageView(image);
        this.getChildren().add(imageView);

        //Get screen height and width
        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
        screenWidth = screenBounds.getWidth();
        screenHeight = screenBounds.getHeight();

        //Set map container width and height
        this.setWidth(width());
        this.setHeight(height());
        initContextMenu();
        handleDrag();
        handleClicks();
        placeBillboards();
    }

    /**
     * Handle the Clicks on this MapNode.
     */
    private void handleClicks() {
        setOnMouseClicked(event -> {
            if (bbToAdd != null) {
                //Handle Billboard positioning when the map has been moved
                double layoutX = getLayoutX();
                double layoutY = getLayoutY();
                if (layoutX < 150)
                    layoutX = -layoutX;
                else
                    layoutX = -layoutX;
                if (layoutY < 11)
                    layoutY = -layoutY;
                addBillboard(bbToAdd, event.getSceneX() + layoutX, event.getSceneY() + layoutY);
                placeBillboards();
                bbToAdd = null;
                setCursor(Cursor.DEFAULT);
            }
        });
    }


    /**
     * Method to handle the dragging of the map and specify the borders
     */
    private void handleDrag() {
        this.setOnMousePressed(mouseEvent -> {
            startPosX = mouseEvent.getSceneX();
            startPosY = mouseEvent.getSceneY();
            mouseEvent.consume();
        });

        this.setOnMouseDragged(mouseEvent -> {
            offsetX = mouseEvent.getSceneX() - startPosX;
            offsetY = mouseEvent.getSceneY() - startPosY;

            this.setLayoutX(offsetX + this.getLayoutX());
            this.setLayoutY(offsetY + this.getLayoutY());

            startPosX = mouseEvent.getSceneX();
            startPosY = mouseEvent.getSceneY();

            //Verify if the image is going out of the pane. If so, put it back in
            if (this.getLayoutX() <= 0 && this.getLayoutX() + width() <= screenWidth) {
                this.setLayoutX(screenWidth - width());
            } else if (this.getLayoutX() + width() >= screenWidth && this.getLayoutX() >= 150) {
                this.setLayoutX(150);
            }

            if (this.getLayoutY() <= 0 && this.getLayoutY() + height() <= screenHeight) {
                this.setLayoutY(screenHeight - height());
            } else if (this.getLayoutY() + height() >= screenHeight && this.getLayoutY() >= 11) {
                this.setLayoutY(11.0);
            }

            mouseEvent.consume();
        });
    }

    /**
     * Place all the billboards on the MapNode
     */
    public void placeBillboards() {
        for (int i = getChildren().size() - 1; i > 0; i--) {
            if (getChildren().get(i) instanceof BillboardCircle)
                getChildren().remove(i);
        }

        for (Billboard b : map.getBillboards()) {
            BillboardCircle circle = new BillboardCircle(b);
            this.getChildren().add(circle);
        }
    }

    /**
     * Adds a billboard to the Map and to the MapNode
     *
     * @param b    the billboard to add
     * @param posX the position on the X axis of the billboard
     * @param posY the position on the Y axis of the billboard
     */
    public void addBillboard(Billboard b, double posX, double posY) {
        b.setPosX(posX);
        b.setPosY(posY);
        map.getBillboards().add(b);
        placeBillboards();
    }

    /**
     * Remove the Billboard bound to a given BillboardCircle
     *
     * @param c the BillboardCircle to remove with its associated Billboard
     */
    public void removeBillboard(BillboardCircle c) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, strings.getString("deleteBb?"), ButtonType.YES, ButtonType.NO);
        alert.setTitle(strings.getString("deleteBbTitle"));
        alert.setHeaderText("");
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == ButtonType.YES) {
            this.getChildren().remove(c);
            map.getBillboards().remove(c.getBillboard());
            if (c.getMenu() != null && c.getMenu().isDisplayed())
                c.getMenu().playHideAnim();
        }
    }

    /**
     * Replace the old Billboard with the new one
     *
     * @param oldB  the Billboard to replace
     * @param newB  the Billboard that replaces the old one
     * @param index the index of the old Billboard
     */
    public void replaceBillboard(Billboard oldB, Billboard newB, int index) {
        BillboardCircle bon = null;
        for (Node n : getChildren()) {
            if (n instanceof BillboardCircle) {
                if (((BillboardCircle) n).getBillboard() == oldB) {
                    bon = (BillboardCircle) n;
                    break;
                }
            }
        }

        assert bon != null;
        map.getBillboards().set(index, newB);
        placeBillboards();
    }

    /**
     * Apply changes on a customer
     *
     * @param c the customer to modify
     */
    public void applyCustomer(Customer c) {
        map.getCustomers().set(map.getCustomers().indexOf(c), c);
    }

    /**
     * Initialization of the context menu for the MapNode.
     */
    private void initContextMenu() {
        contextMenu = new ContextMenu();
        MenuItem addBillboard = new MenuItem(strings.getString("addBb"));
        addBillboard.setOnAction(event -> {
            //Handle Billboard positioning when the map has been moved
            double layoutX = getLayoutX();
            double layoutY = getLayoutY();
            if (layoutX < 150)
                layoutX = -layoutX;
            else
                layoutX = -contextMenu.getWidth();

            if (layoutY < 11)
                layoutY = -layoutY;

            //Place the new billboard
            Billboard b = new AddBillboardStage().addBillboard();
            if (b != null)
                addBillboard(b, contextMenu.getX() + layoutX, contextMenu.getY() + layoutY);
        });

        contextMenu.getItems().addAll(addBillboard);

        this.setOnContextMenuRequested(event -> {
            if (!(event.getTarget() instanceof BillboardCircle))
                contextMenu.show(this, event.getScreenX(), event.getScreenY());
        });
    }

    /**
     * Save the Map to its save file
     */
    public void save() {
        try {
            FileOutputStream fos = new FileOutputStream(map.getFile());
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(map);
            oos.close();
        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, strings.getString("saveErr"));
            alert.show();
            e.printStackTrace();
        }
    }

    /**
     * Save the Map to a new .map file
     *
     * @param file the file to save the Map
     */
    public void save(File file) {
        map.setFile(file);
        save();
    }

    /**
     * Get the width of the MapNode in function of the image
     *
     * @return the width of the MapNode
     */
    private double width() {
        return (image == null) ? 0.0 : image.getWidth();
    }

    /**
     * Get the height of the MapNode in function of the image
     *
     * @return the height of the MapNode
     */
    private double height() {
        return (image == null) ? 0.0 : image.getHeight();
    }

    public void setBbToAdd(Billboard bbToAdd) {
        this.bbToAdd = bbToAdd;
        setCursor(new ImageCursor(
                new Image(getClass().getResourceAsStream("/raw/billboardCursor.png"))
        ));
    }


    /**
     * Get the Map bound to this MapNode
     *
     * @return the Map bound to this MapNode
     */
    public Map getMap() {
        return map;
    }
}
