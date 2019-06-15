package windows;


import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import main.Billboard;
import main.Customer;
import main.Displayable;

import java.io.File;
import java.util.ArrayList;

/**
 * Class used to create the window to set the rent of the billboards
 *
 * @author Helary Valentin
 */


public class AddRentalStage extends Stage implements Displayable {

    private AnchorPane root = new AnchorPane();

    private ButtonBar bnBar = new ButtonBar();
    private Button bnAnnuler = new Button("Annuler");
    private Button bnValide = new Button("Valider");
    private Button bnDescriptionImage = new Button("Choisir...");
    private Spinner<Integer> tfNbTrancheReserve = new Spinner<>(1, 100, 1, 1);
    private TextArea tfDescription = new TextArea();
    private Label labelClient = new Label("Ajouter un customer : *");
    private Label labelNbTranche = new Label("Nombre de tranches quotidiennes : *");
    private Label labelDescription = new Label("Ajouter la description du contenu du panneau : *");
    private Button bnChoisirClient = new Button("Choisir ...");
    private Label imageDescription = new Label("Ajouter un visuel de votre publicité *");
    private ImageView imagePreview;
    private Label errCli = new Label();
    private Label errDescr = new Label();
    private Label previewClient = new Label();
    private File image;

    private ArrayList<Customer> customers;
    private Customer customer;
    private MainStage owner;
    private Billboard panneau;


    public AddRentalStage(ArrayList<Customer> customers, MainStage owner, Billboard billboard) {
        this.customers = customers;
        this.owner = owner;
        this.panneau = billboard;

        setTitle("Ajouter Rental");
        initModality(Modality.APPLICATION_MODAL);
        setResizable(false);
        getIcons().add(icon);

        tfDescription.setWrapText(true);
        Scene laScene = new Scene(creerContenu(), 550, 500);
        this.setScene(laScene);
        this.sizeToScene();

    }

    private Parent creerContenu() {

        bnBar.getButtons().addAll(bnAnnuler, bnValide);
        root.getChildren().addAll(labelClient, bnChoisirClient, previewClient, labelNbTranche, tfNbTrancheReserve, labelDescription, tfDescription, imageDescription, bnDescriptionImage, bnBar, errCli, errDescr);

        bnChoisirClient.setOnAction(event -> {
            customer = new ChooseCustomerStage(customers, owner).chooseClient();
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
            imagePreview.setImage(new Image("file:" + img.getAbsolutePath()));
            handleErrors();
        });

        tfDescription.setOnKeyReleased(event -> {
            handleErrors();
        });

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

        errCli.setStyle("-fx-text-fill: red");
        errDescr.setStyle("-fx-text-fill: red");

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

    private void handleErrors() {
        if (tfDescription.getText().isEmpty() && imagePreview.getImage() == null) {
            bnValide.setDisable(true);
            errDescr.setText("Vous devez proposer une description textuelle ou visuelle !");//TODO: translate
        } else if (tfDescription.getText().length() < 50 || tfDescription.getText().length() > 1000) {
            bnValide.setDisable(true);
            errDescr.setText("La descrption doit comprendre entre 50 et 1000 caractères. Actuellement : " + tfDescription.getText().length());
        } else {
            errDescr.setText("");
            bnValide.setDisable(false);
        }
        if (customer == null) {
            bnValide.setDisable(true);
            errCli.setText("Vous devez choisir un customer !");
        } else {
            errCli.setText("");
            bnValide.setDisable(false);
        }
    }


}


