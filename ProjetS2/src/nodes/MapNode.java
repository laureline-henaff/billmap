package nodes;

import javafx.geometry.Rectangle2D;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.Dialog;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Modality;
import javafx.stage.Screen;
import main.Billboard;
import main.Map;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class MapNode extends Pane {
    private double startPosX, startPosY, offsetX, offsetY = 0;
    private Image image;
    private ImageView imageView;
    private double screenWidth, screenHeight;
    private Map map;

    /**
     * Construct a map with a background image. To use when creating a new map, not when loading one
     *
     * @param map the <code>Map</code> to link to this map node
     */
    public MapNode(Map map) {
        this.map = map;
        File img = new File(map.getImagePath());
        System.out.println(map.getImagePath());
        //Verify that the image still exists
        if (img.exists())
            image = new Image("file:" + map.getImagePath());
        else {
            Dialog dialog = new ChoiceDialog();
            dialog.setContentText("L'image de la carte n'existe plus !");
            dialog.initModality(Modality.APPLICATION_MODAL);
            dialog.show();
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
        handleDrag();
        placeBillboards();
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

    private void placeBillboards() {
        for (Billboard b : map.getBillboards()) {
            BillboardCircle circle = new BillboardCircle(b);
            this.getChildren().add(circle);
        }
    }

    public void addBillboard(Billboard b, double posX, double posY) {
        b.setPosX(posX);
        b.setPosY(posY);
        map.getBillboards().add(b);
        placeBillboards();
    }

    public void save() {
        try {
            FileOutputStream fos = new FileOutputStream(map.getFile());
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(map);
            oos.close();
        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Erreur lors de la sauvegarde."); //TODO: translate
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
