package nodes;

import javafx.scene.control.ContextMenu;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Circle;
import main.Billboard;
import main.Displayable;
import main.Main;

/**
 * Class to display a billboard on a map, as a pin numbered with the billboard's reference
 *
 * @author Yanis Buis
 */
public class BillboardCircle extends StackPane implements Displayable {
    private static final double SIZE = 44; // Clickable area
    private static final double RADIUS = 14;
    private static final double SELECTED_RADIUS = 17;

    private Billboard billboard;
    private Circle circle;
    private ContextMenu contextMenu;

    public BillboardCircle(Billboard billboard) {
        this.billboard = billboard;

        circle = new Circle(RADIUS);
        circle.getStyleClass().add("pin-circle");
        Label ref = new Label(String.valueOf(billboard.getReferencePanneau()));
        ref.getStyleClass().add("pin-label");
        ref.setMouseTransparent(true);
        getChildren().addAll(circle, ref);

        //Set the color in function of the availability of the billboard
        getStyleClass().addAll("pin", "pin-" + getStatus());

        setPrefSize(SIZE, SIZE);
        setMaxSize(SIZE, SIZE);
        setPickOnBounds(false);

        //posX and posY are the center of the pin
        setLayoutX(billboard.getPosX() - SIZE / 2);
        setLayoutY(billboard.getPosY() - SIZE / 2);

        initContextMenu();
        handleClicks();
    }

    /**
     * @return "dispo" (available), "bientot" (almost available) or "loue" (not available)
     */
    public String getStatus() {
        return statusOf(billboard);
    }

    /**
     * @return the status of a billboard: "dispo", "bientot" or "loue"
     */
    public static String statusOf(Billboard billboard) {
        switch (billboard.getDisponible()) {
            case 1:
                return "dispo";
            case 0:
                return "bientot";
            default:
                return "loue";
        }
    }

    /**
     * Update the color of the pin after the rental of its billboard changed
     */
    public void updateStatus() {
        getStyleClass().removeAll("pin-dispo", "pin-bientot", "pin-loue");
        getStyleClass().add("pin-" + getStatus());
    }

    public Billboard getBillboard() {
        return billboard;
    }

    /**
     * Highlight the pin when its billboard is shown in the details panel
     */
    public void setSelected(boolean selected) {
        getStyleClass().remove("selected");
        if (selected)
            getStyleClass().add("selected");
        circle.setRadius(selected ? SELECTED_RADIUS : RADIUS);
        if (selected)
            toFront();
    }

    private void handleClicks() {
        this.setOnMouseClicked(mouseEvent -> {
            if (mouseEvent.getButton() == MouseButton.PRIMARY && mouseEvent.isStillSincePress()) {
                if (Main.getMainStage() != null)
                    Main.getMainStage().selectBillboard(this);
            }
            mouseEvent.consume();
        });
    }

    private void initContextMenu() {
        contextMenu = new ContextMenu();
        MenuItem delete = new MenuItem(strings.getString("deleteBillboard"));
        delete.setOnAction(event -> {
            if (getParent() instanceof MapNode)
                ((MapNode) getParent()).removeBillboard(this);
        });
        contextMenu.getItems().addAll(delete);
        setOnContextMenuRequested(event -> {
            contextMenu.show(this, event.getScreenX(), event.getScreenY());
            event.consume();
        });
    }
}
