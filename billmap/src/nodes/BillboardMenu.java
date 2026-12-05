package nodes;

import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.shape.SVGPath;
import main.Billboard;
import main.Displayable;
import main.Location;
import main.Main;
import windows.MainStage;
import windows.RentalStage;

import java.util.Optional;

/**
 * Panel on the right of the main window. It displays information on the selected Billboard
 * and the buttons to manage its rental.
 *
 * @author Yanis Buis
 */
public class BillboardMenu extends VBox implements Displayable {
    private Billboard billboard;

    //Button when the Billboard is for rent
    private Button reserveBtn;

    //Button when the Billboard is almost for rent
    private Button renewBtn;

    //Buttons when the Billboard is rented
    private Button cancelRentalBtn;
    private Button modifyRentalBtn;


    public BillboardMenu() {
        getStyleClass().add("detail-panel");
        setPrefWidth(340);
        setMinWidth(300);
        setBillboard(null);
    }

    /**
     * Show a billboard in the panel
     *
     * @param billboard the billboard to show, or null to show a hint instead
     */
    public void setBillboard(Billboard billboard) {
        this.billboard = billboard;
        getChildren().clear();
        if (billboard == null)
            setEmptyState();
        else {
            setInfos();
            setButtons();
        }
    }

    public Billboard getBillboard() {
        return billboard;
    }

    private void setEmptyState() {
        SVGPath icon = Ui.icon(Ui.ICON_PIN);
        icon.getStyleClass().add("muted-icon");
        Label title = new Label(strings.getString("selectBillboard"));
        title.getStyleClass().add("empty-title");
        title.setWrapText(true);
        Label hint = new Label(strings.getString("selectBillboardHint"));
        hint.getStyleClass().add("muted");
        hint.setWrapText(true);

        VBox box = new VBox(10, icon, title, hint);
        box.setAlignment(Pos.CENTER_LEFT);
        getChildren().add(box);
    }

    private void setInfos() {
        String status = statusKey();

        //Reference, address and status
        Label refLbl = new Label(strings.getString("billboardNo").toUpperCase() + " " + billboard.getReferencePanneau());
        refLbl.getStyleClass().add("overline");
        Label addrLbl = new Label(billboard.getAdresse());
        addrLbl.getStyleClass().add("detail-title");
        addrLbl.setWrapText(true);
        VBox titles = new VBox(4, refLbl, addrLbl);
        HBox.setHgrow(titles, Priority.ALWAYS);

        Label badge = new Label(strings.getString(status));
        badge.getStyleClass().addAll("badge", "badge-" + BillboardCircle.statusOf(billboard));
        badge.setMinWidth(Region.USE_PREF_SIZE);
        HBox header = new HBox(12, titles, badge);
        header.setAlignment(Pos.TOP_LEFT);

        //Photo
        SVGPath photoIcon = Ui.icon(Ui.ICON_PHOTO);
        photoIcon.getStyleClass().add("muted-icon");
        Label photoLbl = new Label(strings.getString("noPhoto"));
        photoLbl.getStyleClass().add("muted");
        VBox photo = new VBox(photoIcon, photoLbl);
        photo.getStyleClass().add("photo-placeholder");

        //Price and minimum duration
        HBox stats = new HBox(12,
                statCard(strings.getString("price"), formatAmount(billboard.getTarif()) + " €"),
                statCard(strings.getString("minDuration"), billboard.getTrancheDureeLocation() + " " + strings.getString("days")));

        getChildren().addAll(header, photo, stats);

        //Rental
        if (billboard.getDisponible() != 1) {
            Location location = billboard.getLoca();
            VBox info = new VBox();
            info.getStyleClass().add("info-box");
            info.getChildren().add(infoRow(strings.getString("client"),
                    billboard.getClient() != null ? billboard.getClient().getName() : "—"));
            if (location != null) {
                if (location.getDateDebut() != null && location.getDateFin() != null)
                    info.getChildren().add(infoRow(strings.getString("period"),
                            location.getDateDebut() + " → " + location.getDateFin()));
                String content = location.getDescriptionContenu();
                info.getChildren().add(infoRow(strings.getString("content"),
                        content != null && !content.isEmpty() ? content : "—"));
                if (location.getMontantFacture() != null)
                    info.getChildren().add(infoRow(strings.getString("amount"), formatAmount(location.getMontantFacture()) + " €"));
            }
            getChildren().add(info);
        }
    }

    private void setButtons() {
        reserveBtn = new Button(strings.getString("reserve"));
        reserveBtn.getStyleClass().add("accent");
        renewBtn = new Button(strings.getString("renew"));
        renewBtn.getStyleClass().add("accent");
        cancelRentalBtn = new Button(strings.getString("cancelRental"));
        cancelRentalBtn.getStyleClass().add("danger");
        modifyRentalBtn = new Button(strings.getString("modify"));
        modifyRentalBtn.getStyleClass().add("secondary");
        for (Button b : new Button[]{reserveBtn, renewBtn, cancelRentalBtn, modifyRentalBtn}) {
            b.setMaxWidth(Double.MAX_VALUE);
        }
        reserveBtn.setOnAction(event -> openRental(RentalStage.Mode.RESERVE));
        renewBtn.setOnAction(event -> openRental(RentalStage.Mode.RENEW));
        modifyRentalBtn.setOnAction(event -> openRental(RentalStage.Mode.MODIFY));
        cancelRentalBtn.setOnAction(event -> cancelRental());

        HBox rentalBtns = new HBox(8, modifyRentalBtn, cancelRentalBtn);
        HBox.setHgrow(modifyRentalBtn, Priority.ALWAYS);
        HBox.setHgrow(cancelRentalBtn, Priority.ALWAYS);

        VBox actions = new VBox(8);
        switch (billboard.getDisponible()) {
            case 1:
                actions.getChildren().add(reserveBtn);
                break;
            case 0:
                actions.getChildren().addAll(renewBtn, rentalBtns);
                break;
            case -1:
                actions.getChildren().add(rentalBtns);
                break;
        }

        //Push the buttons to the bottom of the panel
        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);
        getChildren().addAll(spacer, actions);
    }

    /**
     * Open the window to book the billboard, modify or renew its rental
     */
    private void openRental(RentalStage.Mode mode) {
        MainStage mainStage = Main.getMainStage();
        if (mainStage == null || mainStage.getMapNode() == null)
            return;
        Billboard current = billboard;
        RentalStage stage = new RentalStage(current, mainStage.getMapNode().getMap().getClients(), mode);
        stage.showAndWait();
        if (stage.isConfirmed())
            mainStage.billboardUpdated(current);
    }

    /**
     * Ask for a confirmation, then cancel the rental of the billboard
     */
    private void cancelRental() {
        Billboard current = billboard;
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(strings.getString("cancelRental"));
        alert.setHeaderText(strings.getString("cancelRentalHeader") + " " + current.getReferencePanneau() + " ?");
        alert.setContentText(strings.getString("cancelRentalText"));
        ButtonType yes = new ButtonType(strings.getString("cancelRental"), ButtonBar.ButtonData.OK_DONE);
        ButtonType no = new ButtonType(strings.getString("keepRental"), ButtonBar.ButtonData.CANCEL_CLOSE);
        alert.getButtonTypes().setAll(no, yes);
        Ui.style(alert.getDialogPane());
        ((Button) alert.getDialogPane().lookupButton(yes)).getStyleClass().add("danger");
        Optional<ButtonType> result = alert.showAndWait();
        if (result.isPresent() && result.get() == yes) {
            current.annulerLocation();
            if (Main.getMainStage() != null)
                Main.getMainStage().billboardUpdated(current);
        }
    }

    private String statusKey() {
        switch (billboard.getDisponible()) {
            case 1:
                return "available";
            case 0:
                return "soonAvailable";
            default:
                return "rented";
        }
    }

    private static VBox statCard(String label, String value) {
        Label labelLbl = new Label(label);
        labelLbl.getStyleClass().add("stat-label");
        Label valueLbl = new Label(value);
        valueLbl.getStyleClass().add("stat-value");
        VBox card = new VBox(labelLbl, valueLbl);
        card.getStyleClass().add("stat-card");
        card.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(card, Priority.ALWAYS);
        return card;
    }

    private static HBox infoRow(String label, String value) {
        Label labelLbl = new Label(label);
        labelLbl.getStyleClass().add("muted");
        Label valueLbl = new Label(value);
        valueLbl.getStyleClass().add("info-value");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        return new HBox(8, labelLbl, spacer, valueLbl);
    }

    private static String formatAmount(double amount) {
        if (amount == Math.rint(amount))
            return String.format("%.0f", amount);
        return String.format("%.2f", amount);
    }
}
