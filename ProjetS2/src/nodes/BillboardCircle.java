package nodes;

import javafx.scene.Cursor;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Tooltip;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import main.Billboard;
import main.Date;
import main.Displayable;
import windows.ModifyBillboardStage;

/**
 * Class to display a billboard on a map
 *
 * @author Yanis Buis
 * @see Billboard
 */
public class BillboardCircle extends Circle implements Displayable {
    private Billboard billboard;
    private final Color PAS_OK = Color.RED;
    private final Color BIENTOT_OK = Color.YELLOW;
    private final Color OK = Color.LIMEGREEN;
    private BillboardMenu menu;
    private ContextMenu contextMenu;
    private double startPosX, startPosY, offsetX, offsetY = 0.0;
    private boolean dragging = false;

    /**
     * Constructor to create a new BillboardCircle from a Billboard
     *
     * @param billboard the billboard that will define how this Circle is shown
     */
    public BillboardCircle(Billboard billboard) {
        this.billboard = billboard;


        //Check the state of the billboard
        if (billboard.getLoca() != null)
            billboard.getLoca().panneauRenouvelable();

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
        handleDrag();
        setTooltip();
    }

    /**
     * Get the billboard bound to this BillboardCircle
     *
     * @return the billboard bound to this BillboardCircle
     */
    public Billboard getBillboard() {
        return billboard;
    }

    /**
     * Handle the clicks on this Circle. When clicking on this, a menu shows.
     */
    private void handleClicks() {
        this.setOnMouseClicked(mouseEvent -> {
            AnchorPane root = (AnchorPane) getScene().getRoot();
            if (!dragging) {
                if (mouseEvent.getButton() == MouseButton.PRIMARY) {
                    //If the menu is displayed
                    if (root.getChildren().contains(menu)) {
                        menu.playHideAnim();
                    } else { //If there is no menu displayed
                        menu = new BillboardMenu(billboard);
                        root.getChildren().add(menu);
                        AnchorPane.setBottomAnchor(menu, 0.0);
                        AnchorPane.setTopAnchor(menu, 25.0);
                        menu.layoutXProperty().set(getScene().getWidth());
                        menu.playShowAnim();
                    }
                }
            } else dragging = false;
        });
    }

    /**
     * Set the information that are displayed when the mouse moves over this.
     */
    private void setTooltip() {
        String descr = "";

        String descrFree = strings.getString("price") + " : " + billboard.getTarif() + "\n"
                + strings.getString("location") + " : " + billboard.getAdresse() + "\n"
                + strings.getString("reference") + " : " + billboard.getReferencePanneau() + "\n"
                + strings.getString("duration") + " : " + billboard.getTrancheDureeLocation();

        switch (billboard.getDisponible()) {
            case 1:
                descr = descrFree;
                break;
            case 0:
                descr = descrFree + "\n" + strings.getString("tenant") + " : " + billboard.getNomClient() + "\n"
                        + strings.getString("contentDescr") + " : " + billboard.getLoca().getDescriptionContenu();
                break;
            case -1:
                descr = descrFree + "\n" + strings.getString("tenant") + " : " + billboard.getLoca().getCustomer() + "\n"
                        + strings.getString("contentDescr") + " : " + billboard.getLoca().getDescriptionContenu()
                        + "\n" + strings.getString("timeLeft") + " : " + Date.substract(billboard.getDateDebutLoca(), billboard.getDateFinLoca()).getDays() + " " + strings.getString("days");
                break;
        }
        Tooltip t = new Tooltip(descr);

        Tooltip.install(this, t);
    }

    /**
     * Initialize the context menu that shows when right-clicking on this.
     */
    private void initContextMenu() {
        contextMenu = new ContextMenu();
        MenuItem delete = new MenuItem(strings.getString("deleteBb"));
        delete.setOnAction(event -> {
            MapNode parent = (MapNode) this.getParent();
            parent.removeBillboard(this);
        });

        MenuItem modify = new MenuItem(strings.getString("modify"));
        modify.setOnAction(event -> {
            new ModifyBillboardStage(billboard).showAndWait();
            if (menu != null)
                menu.update();
        });

        contextMenu.getItems().addAll(modify, delete);
        setOnContextMenuRequested(event -> contextMenu.show(this, event.getSceneX(), event.getSceneY()));
    }

    /**
     * Method to handle the dragging of the circle and specify the borders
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

            this.setCenterX(offsetX + this.getCenterX());
            billboard.setPosX(getCenterX());
            this.setCenterY(offsetY + this.getCenterY());
            billboard.setPosY(getCenterY());

            startPosX = mouseEvent.getSceneX();
            startPosY = mouseEvent.getSceneY();
            dragging = true;

            mouseEvent.consume();
        });
    }

    /**
     * Get the menu bound to this circle and billboard
     *
     * @return a BillboardMenu
     */
    public BillboardMenu getMenu() {
        return menu;
    }
}
