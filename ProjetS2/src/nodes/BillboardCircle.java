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

/**
 * Class to display a billboard on a map
 *
 * @author Yanis Buis
 * @see Billboard
 */
public class BillboardCircle extends Circle {
    private Billboard billboard;
    private final Color PAS_OK = Color.RED;
    private final Color BIENTOT_OK = Color.YELLOW;
    private final Color OK = Color.GREEN;
    private BillboardMenu menu;
    private ContextMenu contextMenu;

    /**
     * Constructor to create a new BillboardCircle from a Billboard
     *
     * @param billboard the billboard that will define how this Circle is shown
     */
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
        });
    }

    /**
     * Set the information that are displayed when the mouse moves over this.
     */
    private void setTooltip() {
        String descr = "";

        String descrFree = "Tarif : " + billboard.getTarif() + "\n"
                + "Localisation : " + billboard.getAdresse() + "\n"
                + "Référence : " + billboard.getReferencePanneau() + "\n"
                + "Durée de location : " + billboard.getTrancheDureeLocation();

        switch (billboard.getDisponible()) {
            case 1:
                descr = descrFree;
                break;
            case 0:
                descr = descrFree + "\nLocataire : " + billboard.getClient() + "\n"
                        + "Description du contenu : " + billboard.getLoca().getDescriptionContenu();
                break;
            case -1:
                descr = descrFree + "\nLocataire : " + billboard.getClient() + "\n"
                        + "Description du contenu : " + billboard.getLoca().getDescriptionContenu()
                        + "\n Temps restant : "; //TODO : do this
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
        MenuItem delete = new MenuItem("Supprimer le panneau");
        delete.setOnAction(event -> {
            MapNode parent = (MapNode) this.getParent();
            parent.getChildren().remove(this);
            parent.getMap().getBillboards().remove(billboard);
        });
        contextMenu.getItems().addAll(delete);
        setOnContextMenuRequested(event -> contextMenu.show(this, event.getSceneX(), event.getSceneY()));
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
