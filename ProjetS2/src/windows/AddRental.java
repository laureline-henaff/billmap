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
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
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

/**
 * Class used to create the window to set the rent of the billboards
 *
 * @author Helary Valentin
 */


public class AddRental extends Stage{

	private AnchorPane root = new AnchorPane();
    private ButtonBar bnBar = new ButtonBar();
    private Button bnAnnuler =  new Button("Annuler");
    private Button bnValide = new Button("Valider");
    private Button bnChoisirClient = new Button("Choisir...");
    private TextField tfNbTrancheReserve = new TextField();
    private TextArea tfDescription = new TextArea();
    private Label labelClient = new Label("Ajouter un client : *") ;
    private Label labelNbTranche = new Label("Nombre de tranches quotidiennes : *");
    private Label labelDescription = new Label("Ajouter la description du contenu du panneau : *");
    private Button bnDescriptionImage = new Button("Choisir ...");
    private Label imageDescription = new Label("Ajouter un visuelle de votre publicité *");

    		
	public AddRental(){
		
        setTitle("Ajouter Location");
        initModality(Modality.APPLICATION_MODAL);
        setResizable(false);
        
        tfDescription.setWrapText(true);
		Scene laScene = new Scene(creerContenu(),550,350);
		this.setScene(laScene);
		this.sizeToScene();
		
	}
	
	Parent creerContenu(){
		
		bnBar.getButtons().addAll(bnAnnuler,bnValide);
		root.getChildren().addAll(labelClient, bnChoisirClient, labelNbTranche, tfNbTrancheReserve, labelDescription, tfDescription,imageDescription, bnDescriptionImage, bnBar);
		
		
        root.setLeftAnchor(labelClient, 20.0);
        root.setTopAnchor(labelClient, 10.0);
   
        root.setLeftAnchor(bnChoisirClient, 150.0);
        root.setTopAnchor(bnChoisirClient, 10.0);
           
        root.setLeftAnchor(labelNbTranche, 20.0);
        root.setTopAnchor(labelNbTranche, 80.0);
               
        root.setLeftAnchor(tfNbTrancheReserve, 20.0);
        root.setTopAnchor(tfNbTrancheReserve, 100.0);
     
        root.setLeftAnchor(labelDescription, 20.0);
        root.setTopAnchor(labelDescription, 150.0);
          
        root.setLeftAnchor(tfDescription, 20.0);
        root.setTopAnchor(tfDescription, 170.0);
        root.setRightAnchor(tfDescription, 20.0);
        root.setBottomAnchor(tfDescription, 70.0);

        root.setLeftAnchor(imageDescription, 20.0);
        root.setTopAnchor(imageDescription, 290.0);
        
        root.setLeftAnchor(bnDescriptionImage, 200.0);
        root.setTopAnchor(bnChoisirClient, 300.0);
        
        root.setRightAnchor(bnBar, 20.0);
        root.setBottomAnchor(bnBar, 10.0);		
		
		return root;
	}
	
	
	
	
	
}


