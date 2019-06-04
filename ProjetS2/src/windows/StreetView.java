package windows;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.scene.Camera;
import javafx.scene.Group;
import javafx.scene.PerspectiveCamera;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Box;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;

public class StreetView extends Stage {

    //Tracks drag starting point for x and y
    private double anchorX, anchorY;
    //Keep track of current angle for x and y
    private double anchorAngleX = 0;
    private double anchorAngleY = 0;
    //We will update these after drag. Using JavaFX property to bind with object
    private final DoubleProperty angleX = new SimpleDoubleProperty(0);
    private final DoubleProperty angleY = new SimpleDoubleProperty(0);

    public StreetView() {
        //Create box
        Box box = new Box(100, 20, 50);

        //Prepare transformable Group container
        Group group = new Group();
        group.getChildren().add(box);

        Camera camera = new PerspectiveCamera();
        Scene scene = new Scene(group, 1400, 800);
        scene.setFill(Color.SILVER);
        scene.setCamera(camera);

        //Move to center of the screen
        box.translateXProperty().set(scene.getWidth() / 2);
        box.translateYProperty().set(scene.getHeight() / 2);
        box.translateZProperty().set(-1200);

        this.setTitle("StreetView");
        this.setScene(scene);

        //Move the box with the mouse
        Rotate xRotate;
        Rotate yRotate;
        camera.getTransforms().addAll(
                xRotate = new Rotate(0, scene.getWidth()/2, scene.getHeight()/2, -1200, Rotate.X_AXIS),
                yRotate = new Rotate(0, 0, 0, 0, Rotate.Y_AXIS)
        );
        xRotate.angleProperty().bind(angleX);
        yRotate.angleProperty().bind(angleY);

        scene.setOnMousePressed(event -> {
            anchorX = event.getSceneX();
            anchorY = event.getSceneY();
            anchorAngleX = angleX.get();
            anchorAngleY = angleY.get();
        });

        scene.setOnMouseDragged(event -> {
            angleX.set(anchorAngleX - (anchorY - event.getSceneY()));
            angleY.set(anchorAngleY + anchorX - event.getSceneX());
        });
    }
}
