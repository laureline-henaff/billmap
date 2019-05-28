package nodes;

import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Screen;
import main.Billboard;

import java.util.ArrayList;

public class Map extends Pane {
    private double startPosX, startPosY, offsetX, offsetY = 0;
    private ImageView imageView;
    private double screenWidth, screenHeight;
    private Image mapImage;
    private ArrayList<Billboard> billboards;

    /**
     * Construct a map with a background image. To use when creating a new map, not when loading one
     *
     * @param mapImage the <code>Image</code> to put in the background of the map
     */
    public Map(Image mapImage) {
        this.mapImage = mapImage;
        imageView = new ImageView(mapImage);
        this.getChildren().add(imageView);

        //Get screen height and width
        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
        screenWidth = screenBounds.getWidth();
        screenHeight = screenBounds.getHeight();

        //Set map container width and height
        this.setWidth(mapImage.getWidth());
        this.setHeight(mapImage.getHeight());
        handleDrag();

        billboards = new ArrayList<>();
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
            if (this.getLayoutX() <= 0 && this.getLayoutX() + mapImage.getWidth() <= screenWidth) {
                this.setLayoutX(screenWidth - mapImage.getWidth());
            } else if (this.getLayoutX() + mapImage.getWidth() >= screenWidth && this.getLayoutX() >= 0) {
                this.setLayoutX(0);
            }

            if (this.getLayoutY() <= 0 && this.getLayoutY() + mapImage.getHeight() <= screenHeight) {
                this.setLayoutY(screenHeight - mapImage.getHeight());
            } else if (this.getLayoutY() + mapImage.getHeight() >= screenHeight && this.getLayoutY() >= 11) {
                this.setLayoutY(11.0);
            }

            mouseEvent.consume();
        });
    }

    private void placeBillboards() {
        for (Billboard b : billboards) {
            BillboardCircle circle = new BillboardCircle(b);
            this.getChildren().add(circle);
            circle.setCenterX(50);
            circle.setCenterY(50);
        }
    }

    public void addBillboard(Billboard b) {
        billboards.add(b);
        placeBillboards();
    }

    public boolean removeBillboard(Billboard b) {
        return billboards.remove(b);
    }

    public Billboard removeBillboard(int i) {
        return billboards.remove(i);
    }

}
