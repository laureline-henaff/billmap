package windows;

import javafx.collections.FXCollections;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import main.Billboard;
import main.Date;
import main.Displayable;
import main.Main;
import nodes.BillboardCircle;
import nodes.MapNode;

import java.util.ArrayList;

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
    private TableView<Billboard> billboardList = new TableView<>();
    private ArrayList<Billboard> bbList;
    private Button bnAdd = new Button(strings.getString("addBb.."));
    private Button bnRemove = new Button(strings.getString("deleteBb"));
    private Button bnModify = new Button(strings.getString("modifyBb"));
    private Button bnGoBack = new Button(strings.getString("back"));

    public BillboardListStage(ArrayList<Billboard> bbl) {
        this.setTitle(strings.getString("billboardList"));
        scene = new Scene(root);
        this.setScene(scene);
        this.getIcons().add(icon);
        this.setResizable(false);
        this.setHeight(600);
        this.setWidth(1000);
        bbList = bbl;
        griserBoutons();
        creerContenu();

        //The list of every actions possible.
        this.bnAdd.setOnAction(e -> new AddBillboardStage(this).addBillboard());

        this.bnRemove.setOnAction(e -> removeBillboard());

        this.bnModify.setOnAction(e -> new ModifyBillboardStage(this, billboardList.getSelectionModel().getSelectedItem(), billboardList.getSelectionModel().getSelectedIndex()).show());

        this.bnGoBack.setOnAction(e -> goBack());

        this.billboardList.getSelectionModel().selectedItemProperty().addListener(e -> griserBoutons());

    }

    private void creerContenu() {

        billboardList.setItems(FXCollections.observableArrayList(bbList));

        TableColumn<Billboard, String> refCol = new TableColumn<>(strings.getString("reference"));
        refCol.setCellValueFactory(new PropertyValueFactory<>("referencePanneau"));

        TableColumn<Billboard, String> adrCol = new TableColumn<>(strings.getString("address"));
        adrCol.setCellValueFactory(new PropertyValueFactory<>("adresse"));

        TableColumn<Billboard, String> dispoCol = new TableColumn<>(strings.getString("availability"));
        dispoCol.setCellValueFactory(new PropertyValueFactory<>("disponibleSt"));//TODO: change disponible display

        TableColumn<Billboard, String> tarifCol = new TableColumn<>(strings.getString("price") + " (€)");
        tarifCol.setCellValueFactory(new PropertyValueFactory<>("tarif"));

        TableColumn<Billboard, String> clientCol = new TableColumn<>(strings.getString("tenant"));
        clientCol.setCellValueFactory(new PropertyValueFactory<>("nomClient"));

        TableColumn<Billboard, Date> dateDCol = new TableColumn<>(strings.getString("startDate"));
        dateDCol.setCellValueFactory(new PropertyValueFactory<>("dateDebutLoca"));

        TableColumn<Billboard, Date> dateFCol = new TableColumn<>(strings.getString("endDate"));
        dateFCol.setCellValueFactory(new PropertyValueFactory<>("dateFinLoca"));

        refCol.setPrefWidth(100);
        adrCol.setPrefWidth(250);
        dispoCol.setPrefWidth(100);
        tarifCol.setPrefWidth(100);
        clientCol.setPrefWidth(150);
        dateDCol.setPrefWidth(150);
        dateFCol.setPrefWidth(150);

        billboardList.getColumns().addAll(refCol, adrCol, dispoCol, tarifCol, clientCol, dateDCol, dateFCol);

        bnBar.getButtons().addAll(bnAdd, bnRemove, bnModify, bnGoBack);
        bnBar.setButtonMinWidth(150);
        root.getChildren().addAll(billboardList, bnBar);
        AnchorPane.setTopAnchor(billboardList, 5.0);
        AnchorPane.setRightAnchor(billboardList, 5.0);
        AnchorPane.setLeftAnchor(billboardList, 5.0);
        AnchorPane.setBottomAnchor(billboardList, 50.0);
        AnchorPane.setRightAnchor(bnBar, 5.0);
        AnchorPane.setBottomAnchor(bnBar, 10.0);
    }

    private void goBack() {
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

    private void removeBillboard() {
        MapNode mapN = Main.getMainStage().getMapNode();
        for (Node n : mapN.getChildren()) {
            if (n instanceof BillboardCircle) {
                if (((BillboardCircle) n).getBillboard() == billboardList.getSelectionModel().getSelectedItem()) {
                    mapN.removeBillboard((BillboardCircle) n);
                    break;
                }
            }
        }
        billboardList.getItems().remove(billboardList.getSelectionModel().getSelectedIndex());
        griserBoutons();
    }

    private void griserBoutons() {
        if ((billboardList.getItems().size() == 0) || (billboardList.getSelectionModel().getSelectedIndex() == -1)) {
            bnRemove.setDisable(true);
            bnModify.setDisable(true);
        } else {
            bnRemove.setDisable(false);
            bnModify.setDisable(false);
        }
    }

    public void updateList(ArrayList<Billboard> bbList) {
        this.bbList = bbList;
        billboardList.setItems(FXCollections.observableArrayList(this.bbList));
        billboardList.refresh();
    }
}
