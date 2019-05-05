package main;

import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Screen;

public class Map extends Pane {
    private double startPosX, startPosY, offsetX, offsetY = 0;
    private ImageView imageView;
    private Image mapImage;

    public Map(Image mapImage) {
        this.mapImage = mapImage;
        imageView = new ImageView(mapImage);
        this.getChildren().add(imageView);

        //Get screen height and width
        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
        double screenWidth = screenBounds.getWidth();
        double screenHeight = screenBounds.getHeight();

        //Set map container width and height
        this.setWidth(screenWidth + (screenWidth - mapImage.getWidth() * 2));
        this.setHeight(screenHeight + (screenHeight - mapImage.getHeight() * 2));
        this.setLayoutX(screenWidth - (this.getWidth() / 2));
        this.setLayoutY(screenHeight + (this.getHeight() / 2));

        this.getStyleClass().add("container");
        System.out.println(getWidth());
        System.out.println(getHeight());
        System.out.println(getLayoutX());
        System.out.println(getLayoutY());

        imageView.setLayoutX(0 - this.getLayoutX());
        imageView.setLayoutY(0 - this.getLayoutY());
        handleDrag();
    }

    public void handleDrag() {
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
            mouseEvent.consume();
        });
    }

    public void setImageMap(Image mapImage) {
        this.mapImage = mapImage;
        this.imageView.setImage(mapImage);
    }
}
