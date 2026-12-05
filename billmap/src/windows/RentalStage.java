package windows;

import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.StringConverter;
import main.Billboard;
import main.Client;
import main.Displayable;
import main.Location;
import nodes.Ui;

import java.time.LocalDate;
import java.util.List;

/**
 * Window to book a billboard, to modify its rental or to renew it.
 */
public class RentalStage extends Stage implements Displayable {

    public enum Mode {RESERVE, MODIFY, RENEW}

    private final Billboard billboard;
    private final List<Client> clients;
    private final Mode mode;
    private boolean confirmed;

    private ComboBox<Client> clientBox;
    private DatePicker startPicker;
    private Spinner<Integer> tranchesSpinner;
    private TextField contentTxt;
    private Label durationLbl;
    private Label periodLbl;
    private Label amountLbl;
    private Button confirmBtn;

    /**
     * @param billboard the billboard to rent
     * @param clients   the clients of the map, among which the user chooses
     * @param mode      book the billboard, modify its rental or renew it
     */
    public RentalStage(Billboard billboard, List<Client> clients, Mode mode) {
        this.billboard = billboard;
        this.clients = clients;
        this.mode = mode;

        String title;
        String confirm;
        switch (mode) {
            case MODIFY:
                title = "Modifier la location";
                confirm = "Enregistrer";
                break;
            case RENEW:
                title = "Renouveler la location";
                confirm = "Renouveler";
                break;
            default:
                title = "Réserver le panneau";
                confirm = "Réserver";
        }
        setTitle(title);

        confirmBtn = new Button(confirm);
        confirmBtn.getStyleClass().add("primary");
        confirmBtn.setDefaultButton(true);
        confirmBtn.setOnAction(event -> apply());
        Button cancelBtn = new Button("Annuler");
        cancelBtn.setCancelButton(true);
        cancelBtn.setOnAction(event -> close());

        Label subtitle = new Label("Panneau n° " + billboard.getReferencePanneau() + " · " + billboard.getAdresse()
                + " · " + format(billboard.getTarif()) + " € pour " + billboard.getTrancheDureeLocation() + " jours");
        VBox form = mode == Mode.RENEW ? renewForm() : rentalForm();
        BorderPane root = Ui.dialog(title, subtitle, form, Ui.spacer(), cancelBtn, confirmBtn);

        setScene(new Scene(root, 560, mode == Mode.RENEW ? 380 : 560));
        Ui.style(getScene());
        setResizable(false);
        initModality(Modality.APPLICATION_MODAL);
        getIcons().add(icon);
        update();
    }

    /**
     * @return true if the user confirmed and the billboard has been changed
     */
    public boolean isConfirmed() {
        return confirmed;
    }

    /**
     * Form to choose the client, the dates and the content of the rental
     */
    private VBox rentalForm() {
        Location current = billboard.getLoca();

        //Client
        clientBox = new ComboBox<>(FXCollections.observableArrayList(clients));
        clientBox.setConverter(new StringConverter<Client>() {
            @Override
            public String toString(Client client) {
                return client == null ? "" : client.getName();
            }

            @Override
            public Client fromString(String string) {
                return null;
            }
        });
        clientBox.setPromptText(clients.isEmpty() ? "Aucun client : ajoutez-en un" : "Choisir un client");
        clientBox.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(clientBox, Priority.ALWAYS);
        if (current != null && current.getClient() != null)
            clientBox.getSelectionModel().select(current.getClient());
        else if (billboard.getClient() != null)
            clientBox.getSelectionModel().select(billboard.getClient());
        clientBox.valueProperty().addListener((obs, oldValue, newValue) -> update());

        Button newClient = new Button("Nouveau client…");
        newClient.setMinWidth(Region.USE_PREF_SIZE);
        newClient.setOnAction(event -> {
            int before = clients.size();
            new AddClientStage().showAndWait();
            clientBox.setItems(FXCollections.observableArrayList(clients));
            if (clients.size() > before)
                clientBox.getSelectionModel().select(clients.get(clients.size() - 1));
        });
        HBox clientRow = new HBox(8, clientBox, newClient);

        //Start date
        startPicker = new DatePicker(current != null && current.getDateDebut() != null
                ? current.getDateDebut().getLocalDate() : LocalDate.now());
        startPicker.setMaxWidth(Double.MAX_VALUE);
        startPicker.valueProperty().addListener((obs, oldValue, newValue) -> update());

        //Duration
        int tranches = current != null ? Math.max(1, current.getNbTrancheReserve()) : 1;
        tranchesSpinner = new Spinner<>(1, 520, tranches);
        tranchesSpinner.setEditable(true);
        tranchesSpinner.setMaxWidth(Double.MAX_VALUE);
        tranchesSpinner.valueProperty().addListener((obs, oldValue, newValue) -> update());
        durationLbl = new Label();
        durationLbl.getStyleClass().add("muted");

        GridPane dates = new GridPane();
        dates.setHgap(16);
        ColumnConstraints half = new ColumnConstraints();
        half.setPercentWidth(50);
        dates.getColumnConstraints().addAll(half, half);
        dates.add(field("Début", startPicker, null), 0, 0);
        dates.add(field("Nombre de périodes", tranchesSpinner, durationLbl), 1, 0);

        //Content
        contentTxt = new TextField(current != null && current.getDescriptionContenu() != null ? current.getDescriptionContenu() : "");
        contentTxt.setPromptText("Campagne ou message affiché");

        return new VBox(14, field("Client", clientRow, null), dates, field("Contenu", contentTxt, null), summary());
    }

    /**
     * Form to choose how long the rental is extended
     */
    private VBox renewForm() {
        tranchesSpinner = new Spinner<>(1, 520, 1);
        tranchesSpinner.setEditable(true);
        tranchesSpinner.setMaxWidth(Double.MAX_VALUE);
        tranchesSpinner.valueProperty().addListener((obs, oldValue, newValue) -> update());
        durationLbl = new Label();
        durationLbl.getStyleClass().add("muted");
        String clientName = billboard.getClient() != null ? billboard.getClient().getName() : "—";
        Label clientLbl = new Label("Client : " + clientName);
        return new VBox(14, clientLbl, field("Prolonger de", tranchesSpinner, durationLbl), summary());
    }

    /**
     * Box showing the dates and the price of the rental
     */
    private VBox summary() {
        periodLbl = new Label();
        periodLbl.getStyleClass().add("info-value");
        amountLbl = new Label();
        amountLbl.getStyleClass().add("info-value");
        VBox box = new VBox(row(mode == Mode.RENEW ? "Nouvelle période" : "Période", periodLbl),
                row(mode == Mode.RENEW ? "Montant total" : "Montant", amountLbl));
        box.getStyleClass().add("info-box");
        return box;
    }

    /**
     * Update the summary and the confirm button after a change
     */
    private void update() {
        int tranches = tranchesSpinner.getValue() == null ? 1 : tranchesSpinner.getValue();
        long days = (long) tranches * billboard.getTrancheDureeLocation();
        durationLbl.setText(tranches + " × " + billboard.getTrancheDureeLocation() + " jours = " + days + " jours");

        if (mode == Mode.RENEW) {
            Location location = billboard.getLoca();
            LocalDate start = location.getDateDebut().getLocalDate();
            LocalDate end = location.getDateFin().getLocalDate().plusDays(days);
            periodLbl.setText(main.Date.FORMAT.format(start) + " → " + main.Date.FORMAT.format(end));
            amountLbl.setText(format((location.getNbTrancheReserve() + tranches) * billboard.getTarif()) + " €");
            confirmBtn.setDisable(false);
            return;
        }

        LocalDate start = startPicker.getValue();
        if (start != null)
            periodLbl.setText(main.Date.FORMAT.format(start) + " → " + main.Date.FORMAT.format(start.plusDays(days)));
        else
            periodLbl.setText("—");
        amountLbl.setText(format(tranches * billboard.getTarif()) + " €");
        confirmBtn.setDisable(clientBox.getValue() == null || start == null);
    }

    private void apply() {
        //Read a value typed in the spinner even if the user did not press Enter
        try {
            tranchesSpinner.getValueFactory().setValue(Integer.parseInt(tranchesSpinner.getEditor().getText().trim()));
        } catch (NumberFormatException ignored) {
            //Keep the last valid value
        }
        int tranches = tranchesSpinner.getValue();
        switch (mode) {
            case RESERVE:
                confirmed = billboard.loue(clientBox.getValue(), tranches, startPicker.getValue(), contentTxt.getText().trim());
                break;
            case MODIFY:
                billboard.modifierLocation(clientBox.getValue(), tranches, startPicker.getValue(), contentTxt.getText().trim());
                confirmed = true;
                break;
            case RENEW:
                billboard.renouveler(tranches);
                confirmed = true;
                break;
        }
        close();
    }

    private static VBox field(String label, javafx.scene.Node input, Label help) {
        Label labelLbl = new Label(label);
        labelLbl.getStyleClass().add("field-label");
        VBox box = new VBox(6, labelLbl, input);
        if (help != null)
            box.getChildren().add(help);
        return box;
    }

    private static HBox row(String label, Label value) {
        Label labelLbl = new Label(label);
        labelLbl.getStyleClass().add("muted");
        return new HBox(8, labelLbl, Ui.spacer(), value);
    }

    private static String format(double amount) {
        if (amount == Math.rint(amount))
            return String.format("%.0f", amount);
        return String.format("%.2f", amount);
    }
}
