package nodes;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import main.Billboard;
import main.Displayable;
import windows.AddRental;
import windows.MainStage;

/**
 * This class displays information on a clicked Billboard and permits to modify its rental
 *
 * @author Yanis Buis
 * @see Billboard
 */
public class BillboardMenu extends VBox implements Displayable {
    private Billboard billboard;

    private Label priceLbl;
    private Label addrLbl;
    private Label refLbl;

    //Button when the Billboard is for rent
    private Button reserveBtn;

    //Button when the Billboard is almost for rent
    private Button renewBtn;

    //Buttons when the Billboard is rented
    private Button cancelRentalBtn;
    private Button modifyRentalBtn;

    private boolean displayed;

    /**
     * Constructor for a BillBoardMenu
     *
     * @param billboard the billboard which is displayed in this menu
     */
    public BillboardMenu(Billboard billboard) {
        this.billboard = billboard;
        this.setStyle("-fx-background-color: white");

        setInfo();
        setButtons();

        setPrefWidth(300);
        displayed = false;
    }

    /**
     * Initialize the labels to the information of the Billboard
     */
    private void setInfo() {
        priceLbl = new Label(strings.getString("price") + " : " + billboard.getTarif());
        addrLbl = new Label(strings.getString("location") + " : " + billboard.getAdresse());
        refLbl = new Label(strings.getString("reference") + " : " + billboard.getReferencePanneau());

        this.getChildren().addAll(priceLbl, addrLbl, refLbl);
    }

    /**
     * Initialize the Buttons of the menu, in function of the state of the Billboard
     */
    private void setButtons() {
        reserveBtn = new Button(strings.getString("reserve"));
        reserveBtn.setOnAction(e -> {
            MainStage owner = (MainStage) getScene().getWindow();
            new AddRental(owner.getMapNode().getMap().getClients(), owner).show();

        });
        renewBtn = new Button(strings.getString("renewRent"));
        cancelRentalBtn = new Button(strings.getString("cancelRent"));
        modifyRentalBtn = new Button(strings.getString("modifRent"));

        switch (billboard.getDisponible()) {
            case 1:
                getChildren().add(reserveBtn);
                break;
            case 0:
                getChildren().addAll(renewBtn, modifyRentalBtn, cancelRentalBtn);
                break;
            case -1:
                getChildren().addAll(modifyRentalBtn, cancelRentalBtn);
                break;
        }
    }

    /**
     * Set the Billboard of this menu
     *
     * @param billboard the billboard to set
     */
    public void setBillboard(Billboard billboard) {
        this.billboard = billboard;
    }

    /**
     * Play the animation to show this menu
     */
    public void playShowAnim() {
        KeyValue kv = new KeyValue(this.layoutXProperty(), getScene().getWidth() - this.getPrefWidth());
        KeyFrame kf = new KeyFrame(Duration.millis(500), kv);
        Timeline timeline = new Timeline(kf);
        timeline.play();
        displayed = true;
    }

    /**
     * Play the animation to hide this menu and remove it from its parents children when done
     */
    public void playHideAnim() {
        KeyValue keyValue = new KeyValue(this.layoutXProperty(), getScene().getWidth());
        KeyFrame keyFrame = new KeyFrame(Duration.millis(500), keyValue);
        Timeline timeline = new Timeline(keyFrame);
        timeline.play();
        //Remove this menu when it has finished hiding itself
        timeline.setOnFinished(event -> {
            ((AnchorPane) getParent()).getChildren().remove(this);
            displayed = false;
        });
    }

    public boolean isDisplayed() {
        return displayed;
    }
}
