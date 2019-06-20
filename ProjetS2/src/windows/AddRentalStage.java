package windows;


import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import main.Billboard;
import main.Customer;

import java.io.File;
import java.util.ArrayList;

/**
 * Class used to create the window to set the rent of the billboards
 *
 * @author Helary Valentin
 */
public class AddRentalStage extends BaseStage {

    private AnchorPane root = new AnchorPane();

    private ButtonBar bnBar = new ButtonBar();
    private Button bnAnnuler = new Button(strings.getString("cancel"));
    private Button bnValide = new Button(strings.getString("validate"));
    private Button bnDescriptionImage = new Button(strings.getString("choose.."));
    private Spinner<Integer> tfNbTrancheReserve = new Spinner<>(1, 100, 1, 1);
    private TextArea tfDescription = new TextArea();
    private Label labelClient = new Label(strings.getString("addCust") + " : *");
    private Label labelNbTranche = new Label(strings.getString("nbDaySlices") + " : *");
    private Label labelDescription = new Label(strings.getString("addDescr") + " : *");
    private Button bnChoisirClient = new Button(strings.getString("choose.."));
    private Label imageDescription = new Label(strings.getString("addVisual") + " *");
    private ImageView imagePreview;
    private Label errCli = new Label();
    private Label errDescr = new Label();
    private Label previewClient = new Label();
    private File image;

    private ArrayList<Customer> customers;
    private Customer customer;
    private MainStage owner;
    private Billboard panneau;


    /**
     * Constructor for an AddRentalStage
     *
     * @param customers the list of customers of the Map
     * @param owner     the Window that called this
     * @param billboard the Billboard which will be rented
     */
    public AddRentalStage(ArrayList<Customer> customers, MainStage owner, Billboard billboard) {
        this.customers = customers;
        this.owner = owner;
        this.panneau = billboard;

        setTitle(strings.getString("addRental"));
        initModality(Modality.APPLICATION_MODAL);
        setResizable(false);

        tfDescription.setWrapText(true);
        Scene laScene = new Scene(creerContenu(), 550, 500);
        this.setScene(laScene);
        this.sizeToScene();

    }

    /**
     * Create all the content of the Window
     *
     * @return the root Node of the Scene
     */
    private Parent creerContenu() {

        bnBar.getButtons().addAll(bnAnnuler, bnValide);
        root.getChildren().addAll(labelClient, bnChoisirClient, previewClient, labelNbTranche, tfNbTrancheReserve, labelDescription, tfDescription, imageDescription, bnDescriptionImage, bnBar, errCli, errDescr);

        bnChoisirClient.setOnAction(event -> {
            customer = new ChooseCustomerStage(customers, owner).chooseCustomer();
            handleErrors();
            if (customer != null)
                previewClient.setText(customer.getName());
            else
                previewClient.setText("");
        });

        bnAnnuler.setOnAction(event -> close());

        bnValide.setDisable(true);

        imagePreview = new ImageView();
        imagePreview.setFitWidth(100);
        imagePreview.setFitHeight(100);
        root.getChildren().add(imagePreview);

        bnDescriptionImage.setOnAction(event -> {
            File img = new ImageExplorer().showOpenDialog(this);
            image = img;
            if (img != null)
                imagePreview.setImage(new Image("file:" + img.getAbsolutePath()));
            handleErrors();
        });

        tfDescription.setOnKeyReleased(event -> handleErrors());

        //Set the action of the Validation button
        bnValide.setOnAction(event -> {

            Billboard newB = panneau.clone();
            if ((tfDescription.getText().isEmpty()) && (image != null)) {
                newB.loue(customer, tfNbTrancheReserve.getValue(), image);
                owner.getMapNode().replaceBillboard(panneau, newB, owner.getMapNode().getMap().getBillboards().indexOf(panneau));
                owner.getMapNode().applyCustomer(customer);
                close();
            } else if (!(tfDescription.getText().isEmpty()) && (image == null)) {
                newB.loue(customer, tfNbTrancheReserve.getValue(), tfDescription.getText());
                owner.getMapNode().replaceBillboard(panneau, newB, owner.getMapNode().getMap().getBillboards().indexOf(panneau));
                owner.getMapNode().applyCustomer(customer);
                close();
            } else {
                newB.loue(customer, tfNbTrancheReserve.getValue(), tfDescription.getText(), image);
                owner.getMapNode().replaceBillboard(panneau, newB, owner.getMapNode().getMap().getBillboards().indexOf(panneau));
                owner.getMapNode().applyCustomer(customer);
                close();
            }
        });

        //Set the color of the error messages
        errCli.setStyle("-fx-text-fill: red");
        errDescr.setStyle("-fx-text-fill: red");

        //Position the elements
        AnchorPane.setLeftAnchor(labelClient, 20.0);
        AnchorPane.setTopAnchor(labelClient, 10.0);

        AnchorPane.setLeftAnchor(bnChoisirClient, 150.0);
        AnchorPane.setTopAnchor(bnChoisirClient, 10.0);

        AnchorPane.setTopAnchor(previewClient, 10.0);
        AnchorPane.setLeftAnchor(previewClient, 280.0);

        AnchorPane.setLeftAnchor(errCli, 250.0);
        AnchorPane.setTopAnchor(errCli, 10.0);

        AnchorPane.setLeftAnchor(labelNbTranche, 20.0);
        AnchorPane.setTopAnchor(labelNbTranche, 80.0);

        AnchorPane.setLeftAnchor(tfNbTrancheReserve, 20.0);
        AnchorPane.setTopAnchor(tfNbTrancheReserve, 100.0);

        AnchorPane.setLeftAnchor(labelDescription, 20.0);
        AnchorPane.setTopAnchor(labelDescription, 150.0);

        AnchorPane.setLeftAnchor(tfDescription, 20.0);
        AnchorPane.setTopAnchor(tfDescription, 170.0);
        AnchorPane.setRightAnchor(tfDescription, 20.0);
        AnchorPane.setBottomAnchor(tfDescription, 170.0);

        AnchorPane.setTopAnchor(errDescr, 340.0);
        AnchorPane.setLeftAnchor(errDescr, 50.0);

        AnchorPane.setLeftAnchor(imageDescription, 20.0);
        AnchorPane.setBottomAnchor(imageDescription, 110.0);

        AnchorPane.setLeftAnchor(bnDescriptionImage, 250.0);
        AnchorPane.setBottomAnchor(bnDescriptionImage, 110.0);

        AnchorPane.setRightAnchor(bnBar, 20.0);
        AnchorPane.setBottomAnchor(bnBar, 10.0);

        AnchorPane.setBottomAnchor(imagePreview, 50.0);
        AnchorPane.setRightAnchor(imagePreview, 80.0);


        return root;
    }

    /**
     * Handle all the possible errors and display messages.
     */
    private void handleErrors() {
        if (tfDescription.getText().isEmpty() && imagePreview.getImage() == null) {
            bnValide.setDisable(true);
            errDescr.setText(strings.getString("missDescrErr"));
        } else if (tfDescription.getText().length() < 50 || tfDescription.getText().length() > 1000) {
            bnValide.setDisable(true);
            errDescr.setText(strings.getString("descrErr") + tfDescription.getText().length());
        } else {
            errDescr.setText("");
            bnValide.setDisable(false);
        }
        if (customer == null) {
            bnValide.setDisable(true);
            errCli.setText(strings.getString("chooseCustErr"));
        } else {
            errCli.setText("");
            bnValide.setDisable(false);
        }
    }


}


