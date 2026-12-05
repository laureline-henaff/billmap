package windows;

import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.TableView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import main.Billboard;
import main.Displayable;

/**
 * This is the window where we can see all the 
 * billboards associated to the map we're working on it.
 * We can add, remove and modify billboards here.
 * 
 * @author Louis Gaubert
 */

public class BillboardListStage extends Stage implements Displayable {

	private Scene scene;
	private AnchorPane root = new AnchorPane();
	private ButtonBar bnBar = new ButtonBar();
	private TableView<Billboard> billboardList = new TableView<Billboard>();
	private Button bnAdd = new Button("Ajouter Panneau");
	private Button bnRemove = new Button("Supprimer Panneau");
	private Button bnModify = new Button("Modifier Panneau");
	private Button bnGoBack = new Button("Retour");
	
	public BillboardListStage(){
        this.setTitle("Liste des panneaux");
        scene = new Scene(root);
        this.setScene(scene);
        nodes.Ui.style(scene);
        this.getIcons().add(icon);
        this.setResizable(true);
        this.setHeight(600);
        this.setWidth(1000);
        this.setMinHeight(200);
        this.setMinWidth(642);
        creerContenu();
        /*
        //The list of every actions possible.
        this.bnAdd.setOnAction( e -> {
        	addBillboard(e);
        });
        
        this.bnRemove.setOnAction( e -> {
        	removeBillboard();
        });
        
        this.bnModify.setOnAction( e -> {
        	modifyBillboard();
        });*/
        
        this.bnGoBack.setOnAction( e -> {
        	goBack();
        });
	}
	
	private Parent creerContenu(){
		bnBar.getButtons().addAll(bnAdd, bnRemove, bnModify, bnGoBack);
		bnBar.setButtonMinWidth(150);
		root.getChildren().addAll(billboardList, bnBar);
		root.setTopAnchor(billboardList, 5.0);
		root.setRightAnchor(billboardList, 5.0);
		root.setLeftAnchor(billboardList, 5.0);
		root.setBottomAnchor(billboardList, 50.0);
		root.setRightAnchor(bnBar, 5.0);
		root.setBottomAnchor(bnBar, 10.0);
		return root;
	}
	
	public void goBack(){
		this.close();
	}

	
	// All getters.
	public AnchorPane getRoot() {
		return root;
	}

	public ButtonBar getBnBar() {
		return bnBar;
	}

	public TableView<Billboard> getBillboardList() {
		return billboardList;
	}

	public Button getBnAdd() {
		return bnAdd;
	}

	public Button getBnRemove() {
		return bnRemove;
	}

	public Button getBnModify() {
		return bnModify;
	}

	public Button getBnGoBack() {
		return bnGoBack;
	}
		
}
