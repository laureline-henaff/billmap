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

/**
 * Class used to see a Billboard in its 3D environment
 * This class is not used in the project as it is not finished at all
 */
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
        Box box2 = new Box(100, 20, 50);
        Box box3 = new Box(100, 20, 50);
        Box box4 = new Box(100, 20, 50);

        //Prepare transformable Group container
        Group group = new Group();
        group.getChildren().addAll(box, box2, box3, box4);

        Camera camera = new PerspectiveCamera();
        Scene scene = new Scene(group, 1400, 800);
        scene.setFill(Color.SILVER);
        scene.setCamera(camera);

        camera.translateXProperty().set(0);
        camera.translateYProperty().set(0);
        camera.translateZProperty().set(0);

        //Move to center of the screen
        box.translateXProperty().set(scene.getWidth() / 2);
        box.translateYProperty().set(scene.getHeight() / 2);
        box.translateZProperty().set(-600);

        box2.translateXProperty().set(scene.getHeight() / 2);
        box2.translateYProperty().set(scene.getHeight() / 2);
        box2.translateZProperty().set(600);

        box3.translateXProperty().set(-600);
        box3.translateYProperty().set(scene.getHeight() / 2);
        box3.translateZProperty().set(0);

        box4.translateXProperty().set(600);
        box4.translateYProperty().set(scene.getHeight() / 2);
        box4.translateZProperty().set(0);

        this.setTitle("StreetView");
        this.setScene(scene);

        //Move the box with the mouse
        Rotate xRotate;
        Rotate yRotate;
        camera.getTransforms().addAll(
                xRotate = new Rotate(0, camera.getTranslateX(), camera.getTranslateY(), camera.getTranslateZ(), Rotate.X_AXIS),
                yRotate = new Rotate(0, camera.getTranslateX(), camera.getTranslateY(), camera.getTranslateZ(), Rotate.Y_AXIS)
        );
        xRotate.angleProperty().bind(angleX);
        yRotate.angleProperty().bind(angleY);
        xRotate.pivotXProperty().bind(camera.layoutXProperty());
        yRotate.pivotXProperty().bind(camera.layoutXProperty());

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

        camera.setRotationAxis(Rotate.Y_AXIS);

        /*AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                camera.rotateProperty().set(camera.getRotate() + 1);
            }
        };
        timer.start();*/
    }
}
