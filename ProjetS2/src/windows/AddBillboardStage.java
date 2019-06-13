package windows;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import main.Client;
import main.Date;
import main.Displayable;
import main.Location;
import main.Main;

public class AddBillboardStage extends Stage implements Displayable{
/*	
	/**
	 * This a window which allows the user to create a new billboard.
	 * 
	 * @author Gaubert Louis
	 */
	
	/*
	private int disponible; //1: available | 0: almost available | -1: not available
    private double tarif;
    private String adresse;
    private int referencePanneau;
    private Location loca; // Link between Location and BillBoard.
    private Date dateDebutLoca; // Used to show the start date of a billboard.
    private Date dateFinLoca; // Used to show the end date of a billboard.
    private boolean renouvellable; // Used to show if the 
    private Client client; // Link between Client and Billboard.
    private String nomClient; // Used to show the client's name of a billboard.
    private int trancheDureeLocation; // this instance variable is the minimum value of day you can rent a billboard. You can choose the number (a positive one) you want.
    private double posX; // posX and posY are used to place a billboard on a map.
	*/
	
	    private AnchorPane root;
	    private Label lblAdresse = new Label("Adresse *");
	    private Label lblTarif = new Label("Tarif");
	    private Label lblTDL = new Label("Nombre de jours à réserver (par tranche)");

	    /**
	     * Constructor for an AddClientStage
	     */
	    public AddBillboardStage() {
	        //TODO: translate all
	        setTitle("Ajouter un panneau");
	        root = new AnchorPane();
	        //setFields();
	        //setButtons();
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
	    /*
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
	    }*/

	    /**
	     * Initialize the Text Fields of this Stage
	     */
	    /*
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
	    }*/
	
}
