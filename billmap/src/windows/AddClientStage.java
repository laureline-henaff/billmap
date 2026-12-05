package windows;

import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import main.Client;
import main.Displayable;
import main.Main;

/**
 * Window that allows the user to add a new client.
 *
 * @author Yanis Buis
 */
public class AddClientStage extends Stage implements Displayable {
    private AnchorPane root;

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

    public AddClientStage() {
        //TODO: translate all
        setTitle("Ajouter un client");
        root = new AnchorPane();
        setFields();
        setButtons();
        setScene(new Scene(root));
        nodes.Ui.style(getScene());
        setMinWidth(550);
        setMinHeight(350);
        setResizable(false);
        initModality(Modality.APPLICATION_MODAL);
        getIcons().add(icon);
    }

    private void setButtons() {
        ButtonBar bar = new ButtonBar();
        okBtn = new Button("Ok");
        okBtn.setDisable(true);
        okBtn.setOnAction(event -> {
            Main.addClient(new Client(nameTxt.getText(), addressTxt.getText(), mailTxt.getText(), telTxt.getText()));
            close();
        });
        cancelBtn = new Button("Annuler");
        cancelBtn.setOnAction(event -> close());

        bar.getButtons().addAll(okBtn, cancelBtn);
        root.getChildren().add(bar);
        AnchorPane.setBottomAnchor(bar, 10.0);
        AnchorPane.setRightAnchor(bar, 10.0);
    }

    private void setFields() {
        nameLbl = new Label("Nom *");
        nameTxt = new TextField();
        addressLbl = new Label("Adresse *");
        addressTxt = new TextField();
        mailLbl = new Label("Mail *");
        mailTxt = new TextField();
        telLbl = new Label("Téléphone *");
        telTxt = new TextField();

        mailError = new Label();
        telError = new Label();
        telError.setStyle("-fx-text-fill: red");
        mailError.setStyle("-fx-text-fill: red");

        AnchorPane.setTopAnchor(nameLbl, 10.0);
        AnchorPane.setTopAnchor(nameTxt, 30.0);
        AnchorPane.setTopAnchor(addressLbl, 80.0);
        AnchorPane.setTopAnchor(addressTxt, 100.0);
        AnchorPane.setTopAnchor(mailLbl, 150.0);
        AnchorPane.setTopAnchor(mailTxt, 170.0);
        AnchorPane.setTopAnchor(telLbl, 230.0);
        AnchorPane.setTopAnchor(telTxt, 250.0);

        AnchorPane.setLeftAnchor(nameLbl, 20.0);
        AnchorPane.setLeftAnchor(nameTxt, 20.0);
        AnchorPane.setLeftAnchor(addressLbl, 20.0);
        AnchorPane.setLeftAnchor(addressTxt, 20.0);
        AnchorPane.setLeftAnchor(mailLbl, 20.0);
        AnchorPane.setLeftAnchor(mailTxt, 20.0);
        AnchorPane.setLeftAnchor(telLbl, 20.0);
        AnchorPane.setLeftAnchor(telTxt, 20.0);

        AnchorPane.setTopAnchor(mailError, 175.0);
        AnchorPane.setTopAnchor(telError, 255.0);
        AnchorPane.setLeftAnchor(mailError, 180.0);
        AnchorPane.setLeftAnchor(telError, 180.0);

        nameTxt.setOnKeyReleased(keyReleased);
        addressTxt.setOnKeyReleased(keyReleased);
        mailTxt.setOnKeyReleased(keyReleased);
        telTxt.setOnKeyReleased(keyReleased);

        root.getChildren().addAll(nameLbl, nameTxt, addressLbl, addressTxt, mailLbl, mailTxt, telLbl, telTxt, mailError, telError);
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
