package windows;

import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import main.Billboard;
import main.Displayable;
import nodes.Ui;

import java.util.List;

/**
 * This is the window where we can see all the
 * billboards associated to the map we're working on it.
 * We can add, remove and modify billboards here.
 *
 * @author Louis Gaubert
 */

public class BillboardListStage extends Stage implements Displayable {

	private Scene scene;
	private BorderPane root;
	private TableView<Billboard> billboardList = new TableView<Billboard>();
	private Button bnAdd = new Button("Ajouter Panneau");
	private Button bnRemove = new Button("Supprimer Panneau");
	private Button bnModify = new Button("Modifier Panneau");
	private Button bnGoBack = new Button("Fermer");

	/**
	 * @param billboards the billboards of the map we're working on
	 */
	public BillboardListStage(List<Billboard> billboards){
        this.setTitle("Liste des panneaux");
        creerContenu(billboards);
        scene = new Scene(root, 1000, 600);
        this.setScene(scene);
        Ui.style(scene);
        this.getIcons().add(icon);
        this.setResizable(true);
        this.setMinHeight(300);
        this.setMinWidth(700);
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
        //These actions are not available yet
        bnAdd.setDisable(true);
        bnRemove.setDisable(true);
        bnModify.setDisable(true);
        bnRemove.getStyleClass().add("danger");
        bnGoBack.setCancelButton(true);

        this.bnGoBack.setOnAction( e -> {
        	goBack();
        });
	}

	private void creerContenu(List<Billboard> billboards){
		TableColumn<Billboard, Number> refCol = new TableColumn<>("Réf.");
		refCol.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getReferencePanneau()));
		refCol.setMaxWidth(80);
		TableColumn<Billboard, String> addrCol = new TableColumn<>("Adresse");
		addrCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getAdresse()));
		TableColumn<Billboard, String> priceCol = new TableColumn<>("Tarif");
		priceCol.setCellValueFactory(c -> new SimpleStringProperty(String.format("%.2f €", c.getValue().getTarif())));
		TableColumn<Billboard, String> durationCol = new TableColumn<>("Durée minimale");
		durationCol.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTrancheDureeLocation() + " jours"));
		TableColumn<Billboard, String> statusCol = new TableColumn<>("État");
		statusCol.setCellValueFactory(c -> new SimpleStringProperty(status(c.getValue())));
		TableColumn<Billboard, String> clientCol = new TableColumn<>("Client");
		clientCol.setCellValueFactory(c -> new SimpleStringProperty(
				c.getValue().getClient() != null ? c.getValue().getClient().getName() : "—"));

		billboardList.getColumns().add(refCol);
		billboardList.getColumns().add(addrCol);
		billboardList.getColumns().add(priceCol);
		billboardList.getColumns().add(durationCol);
		billboardList.getColumns().add(statusCol);
		billboardList.getColumns().add(clientCol);
		billboardList.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
		billboardList.setPlaceholder(new Label("Aucun panneau sur cette carte. Faites un clic droit sur la carte pour en ajouter un."));
		billboardList.setItems(FXCollections.observableArrayList(billboards));

		int n = billboards.size();
		Label count = new Label(n == 0 ? "Aucun panneau sur cette carte." : n + (n > 1 ? " panneaux" : " panneau") + " sur cette carte.");
		root = Ui.dialog("Panneaux", count, billboardList, bnAdd, bnModify, bnRemove, Ui.spacer(), bnGoBack);
	}

	private String status(Billboard billboard) {
		switch (billboard.getDisponible()) {
			case 1:
				return strings.getString("available");
			case 0:
				return strings.getString("soonAvailable");
			default:
				return strings.getString("rented");
		}
	}

	public void goBack(){
		this.close();
	}


	// All getters.
	public BorderPane getRoot() {
		return root;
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
