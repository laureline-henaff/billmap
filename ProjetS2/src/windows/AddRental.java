package windows;


import java.util.ArrayList;

import javafx.event.ActionEvent;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.MouseDragEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import main.Client;




public class AddRental extends Stage{

	private AnchorPane root = new AnchorPane();
    private ButtonBar bnBar = new ButtonBar();
    private Button bnAnnuler =  new Button("Annuler");
    private Button bnValide = new Button("Valider");
    private Button bnChoisirClient = new Button("Choisir...");
    private TextField tfNbTrancheReserve = new TextField();
    private TextField tfDescription = new TextField();
    private Label labelClient = new Label("Ajouter un client : *") ;
    private Label labelNbTranche = new Label("Nombre de tranches quotidiennes : *");
    private Label labelDescription = new Label("Ajouter la description du contenu du panneau : *");
		
	public AddRental(){
		
        setTitle("Ajouter Location");
        initModality(Modality.APPLICATION_MODAL);
        setResizable(false);
        
		Scene laScene = new Scene(creerContenu(),800,500);
		this.setScene(laScene);
		this.sizeToScene();
		
	}
	
	Parent creerContenu(){
		
		bnBar.getButtons().addAll(bnAnnuler,bnValide);
		root.getChildren().addAll(labelClient, bnChoisirClient, labelNbTranche, tfNbTrancheReserve, labelDescription, tfDescription);
		
		
        root.setLeftAnchor(labelClient, 0.0);
        root.setTopAnchor(labelClient, 0.0);
        root.setRightAnchor(labelClient, 0.0);
        root.setBottomAnchor(labelClient, 50.0);
		
		
		
		return root;
	}
	
	
	
	
	
}


