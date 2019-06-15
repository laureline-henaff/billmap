package nodes;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import main.Billboard;
import main.Date;
import main.Displayable;
import windows.AddRentalStage;
import windows.MainStage;

import java.util.Optional;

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

    //Content when the Billboard is for rent
    private Button reserveBtn;

    //Content when the Billboard is almost for rent
    private Button renewBtn;
    private Label custNameLbl;
    private Label remainingTimeLbl;
    private Label datesLbl;
    private Label descrLbl;
    private Label billLbl;

    //Content when the Billboard is rented
    private Button modifyRentalBtn;
    private ImageView bbImage;

    /**
     * Boolean value that is true if this is displayed, false other way
     */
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
        setSpacing(10);
    }

    /**
     * Initialize the labels to the information of the Billboard
     */
    private void setInfo() {
        //TODO translate
        priceLbl = new Label(strings.getString("price") + " : " + billboard.getTarif());
        addrLbl = new Label(strings.getString("location") + " : " + billboard.getAdresse());
        refLbl = new Label(strings.getString("reference") + " : " + billboard.getReferencePanneau());

        bbImage = new ImageView();

        this.getChildren().addAll(bbImage, priceLbl, addrLbl, refLbl);

        if (billboard.getLoca() != null) {
            custNameLbl = new Label("Client : " + billboard.getNomClient());
            datesLbl = new Label("Dates : " + billboard.getDateDebutLoca() + " / " + billboard.getDateFinLoca());
            remainingTimeLbl = new Label("Temps restant : " + Date.substract(billboard.getDateDebutLoca(), billboard.getDateFinLoca()).getDays() + " jours");
            billLbl = new Label("Facture : " + billboard.getLoca().getMontantFacture() + " euros");

            if (billboard.getLoca().getImagePath() != null && !billboard.getLoca().getImagePath().isEmpty()) {
                bbImage.setFitWidth(150);
                bbImage.setFitHeight(150);
                bbImage.setImage(new Image("file:" + billboard.getLoca().getImagePath()));
            }
            if (billboard.getLoca().getDescriptionContenu() != null && !billboard.getLoca().getDescriptionContenu().isEmpty())
                descrLbl = new Label(billboard.getLoca().getDescriptionContenu());

            this.getChildren().addAll(custNameLbl, datesLbl, remainingTimeLbl, descrLbl, billLbl);
        }
    }

    //TODO: place the elements so it is beautiful

    /**
     * Initialize the Buttons of the menu, in function of the state of the Billboard
     */
    private void setButtons() {
        reserveBtn = new Button(strings.getString("reserve"));
        reserveBtn.setOnAction(e -> {
            MainStage owner = (MainStage) getScene().getWindow();
            new AddRentalStage(owner.getMapNode().getMap().getCustomers(), owner, billboard).showAndWait();
            update();
        });
        renewBtn = new Button(strings.getString("renewRent"));
        renewBtn.setOnAction(event -> {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Voulez-vous vraiment renouveller la location ?", ButtonType.YES, ButtonType.NO);//TODO: translate
            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent())
                billboard.getLoca().renouvellerLocation();
        });
        modifyRentalBtn = new Button(strings.getString("modifRent"));
        modifyRentalBtn.setOnAction(event -> {
            //TODO: open modify rental window
        });

        switch (billboard.getDisponible()) {
            case 1:
                getChildren().add(reserveBtn);
                break;
            case 0:
                getChildren().addAll(renewBtn, modifyRentalBtn);
                break;
            case -1:
                getChildren().addAll(modifyRentalBtn);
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

    public void update() {
        getChildren().removeAll(getChildren());
        setInfo();
        setButtons();
    }

    public boolean isDisplayed() {
        return displayed;
    }
}
