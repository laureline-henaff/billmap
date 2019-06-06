package nodes;

import javafx.scene.Cursor;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import main.Billboard;

/**
 * Class to display a billboard on a map
 *
 * @author Yanis Buis
 */
public class BillboardCircle extends Circle {
    private Billboard billboard;
    private final Color PAS_OK = Color.RED;
    private final Color BIENTOT_OK = Color.YELLOW;
    private final Color OK = Color.GREEN;
    private BillboardMenu menu;
    private ContextMenu contextMenu;


    public BillboardCircle(Billboard billboard) {
        this.billboard = billboard;

        //Set color in function of the availability of the billboard
        switch (billboard.getDisponible()) {
            case 1:
                this.setFill(OK);
                break;
            case 0:
                this.setFill(BIENTOT_OK);
                break;
            case -1:
                this.setFill(PAS_OK);
                break;
        }

        setCenterX(billboard.getPosX());
        setCenterY(billboard.getPosY());

        this.setRadius(20);
        this.setCursor(Cursor.HAND);
        initContextMenu();
        handleClicks();
    }

    public Billboard getBillboard() {
        return billboard;
    }

    private void handleClicks() {
        this.setOnMouseClicked(mouseEvent -> {
            AnchorPane root = (AnchorPane) getScene().getRoot();
            if (mouseEvent.getButton() == MouseButton.PRIMARY) {
                //If the menu is displayed
                if (root.getChildren().contains(menu)) {
                    menu.playHideAnim();
                } else { //If there is no menu displayed
                    menu = new BillboardMenu(billboard);
                    menu.setPrefWidth(100);
                    root.getChildren().add(menu);
                    AnchorPane.setBottomAnchor(menu, 0.0);
                    AnchorPane.setTopAnchor(menu, 25.0);
                    menu.layoutXProperty().set(getScene().getWidth());
                    menu.playShowAnim();
                }
            }
        });
    }

    private void initContextMenu() {
        contextMenu = new ContextMenu();
        MenuItem delete = new MenuItem("Supprimer le panneau");
        delete.setOnAction(event -> {
            MapNode parent = (MapNode) this.getParent();
            parent.getChildren().remove(this);
            parent.getMap().getBillboards().remove(billboard);
        });
        contextMenu.getItems().addAll(delete);
        setOnContextMenuRequested(event -> contextMenu.show(this, event.getSceneX(), event.getSceneY()));
    }

    public BillboardMenu getMenu() {
        return menu;
    }
}
