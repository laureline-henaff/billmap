package windows;

import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import main.Client;
import main.Displayable;
import main.Main;
import nodes.Ui;

/**
 * Window that allows the user to add a new client.
 *
 * @author Yanis Buis
 */
public class AddClientStage extends Stage implements Displayable {
    private BorderPane root;
    private GridPane form;

    private Label nameLbl;
    private TextField nameTxt;

    private Label addressLbl;
    private TextField addressTxt;

    private Label mailLbl;
    private TextField mailTxt;

    private Label telLbl;
    private TextField telTxt;

    private Label telError;
    private Label mailError;

    private Button okBtn;
    private Button cancelBtn;

    private Label heading;

    public AddClientStage() {
        //TODO: translate all
        setTitle("Ajouter un client");
        setFields();
        setButtons();
        Label subtitle = new Label("Tous les champs sont obligatoires.");
        root = Ui.dialog("Ajouter un client", subtitle, form, cancelBtn, okBtn);
        heading = (Label) root.lookup(".dialog-title");
        setScene(new Scene(root, 560, 420));
        Ui.style(getScene());
        setResizable(false);
        initModality(Modality.APPLICATION_MODAL);
        getIcons().add(icon);
    }

    /**
     * Change the title shown at the top of the window
     */
    protected void setHeading(String text) {
        setTitle(text);
        heading.setText(text);
    }

    private void setButtons() {
        okBtn = new Button("Ajouter");
        okBtn.getStyleClass().add("primary");
        okBtn.setDefaultButton(true);
        okBtn.setDisable(true);
        okBtn.setOnAction(event -> {
            Main.addClient(new Client(nameTxt.getText(), addressTxt.getText(), mailTxt.getText(), telTxt.getText()));
            close();
        });
        cancelBtn = new Button("Annuler");
        cancelBtn.setCancelButton(true);
        cancelBtn.setOnAction(event -> close());
    }

    private void setFields() {
        nameLbl = new Label("Nom");
        nameTxt = new TextField();
        nameTxt.setPromptText("Nom du client ou de l'entreprise");
        addressLbl = new Label("Adresse");
        addressTxt = new TextField();
        addressTxt.setPromptText("Numéro, rue, ville");
        mailLbl = new Label("Mail");
        mailTxt = new TextField();
        mailTxt.setPromptText("john.doe@mail.com");
        telLbl = new Label("Téléphone");
        telTxt = new TextField();
        telTxt.setPromptText("0137863322");

        mailError = new Label();
        telError = new Label();
        mailError.getStyleClass().add("field-error");
        telError.getStyleClass().add("field-error");
        mailError.setWrapText(true);
        telError.setWrapText(true);

        nameTxt.setOnKeyReleased(keyReleased);
        addressTxt.setOnKeyReleased(keyReleased);
        mailTxt.setOnKeyReleased(keyReleased);
        telTxt.setOnKeyReleased(keyReleased);

        //Name and address on the whole width, mail and phone side by side
        GridPane grid = new GridPane();
        grid.setHgap(16);
        grid.setVgap(14);
        ColumnConstraints half = new ColumnConstraints();
        half.setPercentWidth(50);
        grid.getColumnConstraints().addAll(half, half);
        grid.add(field(nameLbl, nameTxt, null), 0, 0, 2, 1);
        grid.add(field(addressLbl, addressTxt, null), 0, 1, 2, 1);
        grid.add(field(mailLbl, mailTxt, mailError), 0, 2);
        grid.add(field(telLbl, telTxt, telError), 1, 2);
        form = grid;
    }

    private static VBox field(Label label, TextField input, Label error) {
        label.getStyleClass().add("field-label");
        label.setLabelFor(input);
        VBox box = new VBox(6, label, input);
        if (error != null)
            box.getChildren().add(error);
        return box;
    }

    private EventHandler<KeyEvent> keyReleased = event -> {
        if (hasErrors())
            okBtn.setDisable(true);
        else
            okBtn.setDisable(false);
    };

    private boolean hasErrors() {
        boolean errors = false;
        if (nameTxt.getText().isEmpty() || addressTxt.getText().isEmpty() || mailTxt.getText().isEmpty() || telTxt.getText().isEmpty())
            errors = true;

        if (!telTxt.getText().matches("[0-9]{10}") && !telTxt.getText().isEmpty()) {
            telError.setText("Le numéro de téléphone devrait ressembler à : 0137863322");
            errors = true;
        } else
            telError.setText("");

        if (!mailTxt.getText().matches(("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$")) && !mailTxt.getText().isEmpty()) {
            mailError.setText("L'adresse mail devrait ressembler à : john.doe@mail.com");
            errors = true;
        } else
            mailError.setText("");

        return errors;
    }

    public void setName(String name) {
        nameTxt.setText(name);
    }

    public void setAddress(String address) {
        addressTxt.setText(address);
    }

    public void setMail(String mail) {
        mailTxt.setText(mail);
    }

    public void setPhone(String phone) {
        telTxt.setText(phone);
    }

    public String getName() {
        return nameTxt.getText();
    }

    public String getAddress() {
        return addressTxt.getText();
    }

    public String getMail() {
        return mailTxt.getText();
    }

    public String getPhone() {
        return telTxt.getText();
    }

    public Button getOkBtn() {
        return okBtn;
    }
}
