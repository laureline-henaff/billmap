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
import main.Customer;
import main.Displayable;
import main.Main;

/**
 * Window that allows the user to add a new client.
 *
 * @author Yanis Buis
 */
public class AddCustomerStage extends Stage implements Displayable {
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

    /**
     * Constructor for an AddCustomerStage
     */
    public AddCustomerStage() {
        setTitle(strings.getString("addCust"));
        root = new AnchorPane();
        setFields();
        setButtons();
        setScene(new Scene(root));
        setMinWidth(550);
        setMinHeight(350);
        setResizable(false);
        initModality(Modality.APPLICATION_MODAL);
        getIcons().add(icon);
    }

    /**
     * Initialize the buttons of this Stage
     */
    private void setButtons() {
        ButtonBar bar = new ButtonBar();
        okBtn = new Button("Ok");
        okBtn.setDisable(true);
        okBtn.setOnAction(event -> {
            Main.addCustomer(new Customer(nameTxt.getText(), addressTxt.getText(), mailTxt.getText(), telTxt.getText()));
            close();
        });
        cancelBtn = new Button(strings.getString("cancel"));
        cancelBtn.setOnAction(event -> close());

        bar.getButtons().addAll(okBtn, cancelBtn);
        root.getChildren().add(bar);
        AnchorPane.setBottomAnchor(bar, 10.0);
        AnchorPane.setRightAnchor(bar, 10.0);
    }

    /**
     * Initialize the Text Fields of this Stage
     */
    private void setFields() {
        nameLbl = new Label(strings.getString("name") + " *");
        nameTxt = new TextField();
        addressLbl = new Label(strings.getString("address") + " *");
        addressTxt = new TextField();
        mailLbl = new Label(strings.getString("mail") + " *");
        mailTxt = new TextField();
        telLbl = new Label(strings.getString("phone") + " *");
        telTxt = new TextField();

        mailError = new Label();
        telError = new Label();
        telError.setStyle("-fx-text-fill: red");
        mailError.setStyle("-fx-text-fill: red");

        AnchorPane.setTopAnchor(nameLbl, 10.0);
        AnchorPane.setTopAnchor(nameTxt, 10.0);
        AnchorPane.setTopAnchor(addressLbl, 80.0);
        AnchorPane.setTopAnchor(addressTxt, 80.0);
        AnchorPane.setTopAnchor(mailLbl, 150.0);
        AnchorPane.setTopAnchor(mailTxt, 150.0);
        AnchorPane.setTopAnchor(telLbl, 230.0);
        AnchorPane.setTopAnchor(telTxt, 230.0);

        AnchorPane.setLeftAnchor(nameLbl, 20.0);
        AnchorPane.setLeftAnchor(nameTxt, 120.0);
        AnchorPane.setLeftAnchor(addressLbl, 20.0);
        AnchorPane.setLeftAnchor(addressTxt, 120.0);
        AnchorPane.setLeftAnchor(mailLbl, 20.0);
        AnchorPane.setLeftAnchor(mailTxt, 120.0);
        AnchorPane.setLeftAnchor(telLbl, 20.0);
        AnchorPane.setLeftAnchor(telTxt, 120.0);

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

    /**
     * The EventHandler which handles a released key, set to all the Text Fields of this Stage
     */
    private EventHandler<KeyEvent> keyReleased = event -> {
        //Every time a key is released, we check if there are still errors or empty fields
        if (hasErrors())
            okBtn.setDisable(true);
        else
            okBtn.setDisable(false);
    };

    /**
     * Checks if there are errors or empty fields on the Stage. Messages are displayed in this method
     *
     * @return true is there are still errors, false if not
     */
    private boolean hasErrors() {
        boolean errors = false;
        if (nameTxt.getText().isEmpty() || addressTxt.getText().isEmpty() || mailTxt.getText().isEmpty() || telTxt.getText().isEmpty())
            errors = true;

        if (!telTxt.getText().matches("[0-9]{10}") && !telTxt.getText().isEmpty()) {
            telError.setText(strings.getString("telErr"));
            errors = true;
        } else
            telError.setText("");

        if (!mailTxt.getText().matches(("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$")) && !mailTxt.getText().isEmpty()) {
            mailError.setText(strings.getString("mailErr"));
            errors = true;
        } else
            mailError.setText("");

        return errors;
    }

    /**
     * Set the content of the name field
     *
     * @param name the name to set
     */
    public void setName(String name) {
        nameTxt.setText(name);
    }

    /**
     * Set the content of the address field
     *
     * @param address the address to set
     */
    public void setAddress(String address) {
        addressTxt.setText(address);
    }

    /**
     * Set the content of the mail field
     *
     * @param mail the mail to set
     */
    public void setMail(String mail) {
        mailTxt.setText(mail);
    }

    /**
     * Set the content of the phone field
     *
     * @param phone
     */
    public void setPhone(String phone) {
        telTxt.setText(phone);
    }

    /**
     * Gets the content of the name field
     *
     * @return the content of the name field
     */
    public String getName() {
        return nameTxt.getText();
    }

    /**
     * Gets the content of the address field
     *
     * @return the content of the address field
     */
    public String getAddress() {
        return addressTxt.getText();
    }

    /**
     * Gets the content of the mail field
     *
     * @return the content of the address field
     */
    public String getMail() {
        return mailTxt.getText();
    }

    /**
     * Gets the content of the phone field
     *
     * @return the content of the phone field
     */
    public String getPhone() {
        return telTxt.getText();
    }

    /**
     * Gets the Ok Button
     *
     * @return the Ok Button
     */
    public Button getOkBtn() {
        return okBtn;
    }
}
