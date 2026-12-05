package nodes;

import javafx.geometry.Point2D;
import javafx.scene.Cursor;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import javafx.scene.transform.Scale;

/**
 * Area of the main window that displays a map. The map can be moved by dragging it
 * and zoomed with the mouse wheel or the zoom buttons.
 */
public class MapViewport extends Pane {
    private static final double MAX_SCALE = 4;

    private MapNode content;
    private final Scale scale = new Scale(1, 1, 0, 0);
    private double zoom = 1, translateX, translateY;
    private double pressX, pressY;
    private boolean moved; // true once the user has moved or zoomed the map
    private Runnable onBackgroundClick;

    public MapViewport() {
        getStyleClass().add("map-viewport");
        setMinSize(0, 0);
        setPrefSize(400, 300);

        //Round the corners of the map
        Rectangle clip = new Rectangle();
        clip.widthProperty().bind(widthProperty());
        clip.heightProperty().bind(heightProperty());
        clip.setArcWidth(32);
        clip.setArcHeight(32);
        setClip(clip);

        widthProperty().addListener((obs, oldValue, newValue) -> onResize());
        heightProperty().addListener((obs, oldValue, newValue) -> onResize());

        handleMouse();
    }

    private void handleMouse() {
        setOnMousePressed(event -> {
            pressX = event.getX();
            pressY = event.getY();
        });

        setOnMouseDragged(event -> {
            if (content == null || event.getButton() != MouseButton.PRIMARY)
                return;
            translateX += event.getX() - pressX;
            translateY += event.getY() - pressY;
            pressX = event.getX();
            pressY = event.getY();
            moved = true;
            setCursor(Cursor.CLOSED_HAND);
            clamp();
            apply();
        });

        setOnMouseReleased(event -> setCursor(Cursor.DEFAULT));

        setOnMouseClicked(event -> {
            if (event.getButton() == MouseButton.PRIMARY && event.isStillSincePress() && onBackgroundClick != null)
                onBackgroundClick.run();
        });

        setOnScroll(event -> {
            if (event.getDeltaY() == 0)
                return;
            zoomAt(event.getDeltaY() > 0 ? 1.15 : 1 / 1.15, event.getX(), event.getY());
            event.consume();
        });
    }

    public void setContent(MapNode mapNode) {
        if (content != null)
            content.getTransforms().remove(scale);
        content = mapNode;
        if (mapNode == null) {
            getChildren().clear();
            return;
        }
        getChildren().setAll(mapNode);
        mapNode.getTransforms().setAll(scale);
        moved = false;
        fit();
    }

    public MapNode getContent() {
        return content;
    }

    public void setOnBackgroundClick(Runnable onBackgroundClick) {
        this.onBackgroundClick = onBackgroundClick;
    }

    public void zoomIn() {
        zoomAt(1.25, getWidth() / 2, getHeight() / 2);
    }

    public void zoomOut() {
        zoomAt(1 / 1.25, getWidth() / 2, getHeight() / 2);
    }

    /**
     * @return the point of the map that is at the center of the visible area, in map coordinates
     */
    public Point2D visibleCenter() {
        return new Point2D((getWidth() / 2 - translateX) / zoom, (getHeight() / 2 - translateY) / zoom);
    }

    private void onResize() {
        //Until the user moves the map, keep it filling the area
        if (!moved)
            fit();
        else {
            clamp();
            apply();
        }
    }

    /**
     * Zoom so that the map fills the whole area
     */
    private void fit() {
        if (content == null || getWidth() <= 0 || getHeight() <= 0 || content.width() <= 0)
            return;
        zoom = Math.max(getWidth() / content.width(), getHeight() / content.height());
        translateX = (getWidth() - content.width() * zoom) / 2;
        translateY = (getHeight() - content.height() * zoom) / 2;
        apply();
    }

    private void zoomAt(double factor, double pivotX, double pivotY) {
        if (content == null || content.width() <= 0)
            return;
        double minZoom = Math.min(getWidth() / content.width(), getHeight() / content.height());
        double newZoom = Math.max(minZoom, Math.min(MAX_SCALE, zoom * factor));
        //Keep the point under the pivot at the same place
        double mapX = (pivotX - translateX) / zoom;
        double mapY = (pivotY - translateY) / zoom;
        zoom = newZoom;
        moved = true;
        translateX = pivotX - mapX * zoom;
        translateY = pivotY - mapY * zoom;
        clamp();
        apply();
    }

    /**
     * Prevent the map from going out of the visible area
     */
    private void clamp() {
        if (content == null)
            return;
        double width = content.width() * zoom;
        double height = content.height() * zoom;
        if (width <= getWidth())
            translateX = (getWidth() - width) / 2;
        else
            translateX = Math.min(0, Math.max(getWidth() - width, translateX));
        if (height <= getHeight())
            translateY = (getHeight() - height) / 2;
        else
            translateY = Math.min(0, Math.max(getHeight() - height, translateY));
    }

    private void apply() {
        if (content == null)
            return;
        scale.setX(zoom);
        scale.setY(zoom);
        content.setLayoutX(translateX);
        content.setLayoutY(translateY);
        //Pins keep the same size whatever the zoom
        content.setPinScale(1 / zoom);
    }
}
