package windows;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import main.Billboard;
import main.Client;
import main.Date;
import main.Displayable;
import main.Location;
import main.Main;

public class AddBillboardStage extends Stage implements Displayable{
	
	/**
	 * This a window which allows the user to create a new billboard.
	 * 
	 * @author Gaubert Louis
	 */	
	    private AnchorPane root;
	    private Label lblAdresse = new Label("Adresse *");
	    private Label lblTarif = new Label("Tarif");
	    private Label lblTDL = new Label("Nombre de jours à réserver (par tranche)");
	    private TextField txtAdresse = new TextField();
	    private TextField txtTarif = new TextField();
	    private TextField txtTDL = new TextField();
	    private ButtonBar bnBar = new ButtonBar();
	    private Button bnValider = new Button("Valider");
	    private Button bnAnnuler = new Button("Annuler");
	    private Billboard billboard;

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
	    
	    private void setButtons() {
	        bnValider.setDisable(true);
	        bnValider.setOnAction(event -> {
	            billboard = new Billboard(Double.parseDouble(txtTarif.getText()), txtAdresse.getText(), Integer.parseInt(txtTDL.getText()));
	            close();
	        });
	        bnAnnuler = new Button("Annuler");
	        bnAnnuler.setOnAction(event -> close());

	        bnBar.getButtons().addAll(bnAnnuler, bnValider);
	        root.getChildren().add(bnBar);
	        AnchorPane.setBottomAnchor(bnBar, 10.0);
	        AnchorPane.setRightAnchor(bnBar, 10.0);
	    }

	    /**
	     * Initialize the Text Fields of this Stage
	     */
	    
	    private void setFields() {
	    	/*
	        mailError = new Label();
	        telError = new Label();
	        telError.setStyle("-fx-text-fill: red");
	        mailError.setStyle("-fx-text-fill: red");
			*/
	        AnchorPane.setTopAnchor(lblAdresse, 10.0);
	        AnchorPane.setTopAnchor(txtAdresse, 30.0);
	        AnchorPane.setTopAnchor(lblTarif, 80.0);
	        AnchorPane.setTopAnchor(txtTarif, 100.0);
	        AnchorPane.setTopAnchor(lblTDL, 150.0);
	        AnchorPane.setTopAnchor(txtTDL, 170.0);

	        AnchorPane.setLeftAnchor(lblAdresse, 20.0);
	        AnchorPane.setLeftAnchor(txtAdresse, 20.0);
	        AnchorPane.setLeftAnchor(lblTarif, 20.0);
	        AnchorPane.setLeftAnchor(txtTarif, 20.0);
	        AnchorPane.setLeftAnchor(lblTDL, 20.0);
	        AnchorPane.setLeftAnchor(txtTDL, 20.0);
	        /*
	        AnchorPane.setTopAnchor(mailError, 175.0);
	        AnchorPane.setTopAnchor(telError, 255.0);
	        AnchorPane.setLeftAnchor(mailError, 180.0);
	        AnchorPane.setLeftAnchor(telError, 180.0);

	        nameTxt.setOnKeyReleased(keyReleased);
	        addressTxt.setOnKeyReleased(keyReleased);
	        mailTxt.setOnKeyReleased(keyReleased);
	        telTxt.setOnKeyReleased(keyReleased);
			*/
	        //root.getChildren().addAll(nameLbl, nameTxt, addressLbl, addressTxt, mailLbl, mailTxt, telLbl, telTxt, mailError, telError);
	    }
	    
	    public Billboard addBillboard(){
	    	this.showAndWait();
	    	return billboard;
	    }
	
}
