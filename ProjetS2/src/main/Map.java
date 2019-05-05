package main;

import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Screen;

public class Map extends Pane {
    private double startPosX, startPosY, offsetX, offsetY = 0;
    private ImageView imageView;

    public Map(Image mapImage) {
        imageView = new ImageView(mapImage);
        this.getChildren().add(imageView);

        //Get screen height and width
        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
        double screenWidth = screenBounds.getWidth();
        double screenHeight = screenBounds.getHeight();

        //Set map container width and height TODO: calculate the right size that the pane must have
        this.setWidth(screenWidth + (screenWidth - mapImage.getWidth() * 2));
        this.setHeight(screenHeight + (screenHeight - mapImage.getHeight() * 2));

        this.getStyleClass().add("container");
        System.out.println(getWidth());
        System.out.println(getHeight());
        handleDrag();
    }

    public void handleDrag() {
        imageView.setOnMousePressed(mouseEvent -> {
            startPosX = mouseEvent.getSceneX();
            startPosY = mouseEvent.getSceneY();
            mouseEvent.consume();
        });

        imageView.setOnMouseDragged(mouseEvent -> {
            offsetX = mouseEvent.getSceneX() - startPosX;
            offsetY = mouseEvent.getSceneY() - startPosY;

            imageView.setLayoutX(offsetX + imageView.getLayoutX());
            imageView.setLayoutY(offsetY + imageView.getLayoutY());

            startPosX = mouseEvent.getSceneX();
            startPosY = mouseEvent.getSceneY();

            //Verify if the image is going out of the pane. If so, put it back in
            if (imageView.getLayoutX() <= this.getLayoutX()) {
                imageView.setLayoutX(this.getLayoutX());
            } else if (imageView.getLayoutX() >= this.getLayoutX() + this.getWidth()) {
                imageView.setLayoutX(this.getLayoutX() + this.getWidth());
            }

            if (imageView.getLayoutY() <= this.getLayoutY()) {
                imageView.setLayoutY(this.getLayoutY());
            } else if (imageView.getLayoutY() >= this.getLayoutY() + this.getHeight()) {
                imageView.setLayoutY(this.getLayoutY() + this.getHeight());
            }

            mouseEvent.consume();
        });
    }
}
