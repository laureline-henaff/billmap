package windows;

import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import main.Client;

import java.util.ArrayList;
import java.util.Optional;

/**
 * This window is the gate to all clients manipulations : add, modify, delete
 *
 * @author Yanis Buis
 */
public class ClientManagementStage extends Stage {
    private AnchorPane root;
    private TableView<Client> clientsTable;
    private ArrayList<Client> clients;
    private ButtonBar buttonBar;
    private Button addBtn;
    private Button deleteBtn;
    private Button modifyBtn;
    private Button backBtn;
    private MainStage ownerWindow;

    public ClientManagementStage(ArrayList<Client> clients, MainStage owner) {
        this.clients = clients;
        ownerWindow = owner;
        setTitle("Gérer les clients");
        initModality(Modality.APPLICATION_MODAL);
        setMinWidth(800);
        setMinHeight(500);
        setResizable(false);
        root = new AnchorPane();
        initTable();
        setButtons();

        setScene(new Scene(root));
    }

    private void initTable() {
        clientsTable = new TableView<>();
        //TODO: translate all
        TableColumn<Client, String> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Client, String> nameCol = new TableColumn<>("Nom");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Client, String> addrCol = new TableColumn<>("Adresse");
        addrCol.setCellValueFactory(new PropertyValueFactory<>("adresse"));

        TableColumn<Client, String> mailCol = new TableColumn<>("Mail");
        mailCol.setCellValueFactory(new PropertyValueFactory<>("mail"));

        TableColumn<Client, String> telCol = new TableColumn<>("Téléphone");
        telCol.setCellValueFactory(new PropertyValueFactory<>("telephone"));

        clientsTable.getColumns().addAll(idCol, nameCol, addrCol, mailCol, telCol);

        clientsTable.setItems(FXCollections.observableArrayList(clients));

        clientsTable.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (clientsTable.getSelectionModel().getSelectedIndex() != -1) {
                modifyBtn.setDisable(false);
                deleteBtn.setDisable(false);
            } else {
                modifyBtn.setDisable(true);
                deleteBtn.setDisable(true);
            }
        });

        root.getChildren().add(clientsTable);
        AnchorPane.setLeftAnchor(clientsTable, 0.0);
        AnchorPane.setTopAnchor(clientsTable, 0.0);
        AnchorPane.setRightAnchor(clientsTable, 0.0);
        AnchorPane.setBottomAnchor(clientsTable, 50.0);
    }

    private void setButtons() {
        addBtn = new Button("Nouveau Client...");
        addBtn.setOnAction(event -> {
            //Let the user create a new Client and wait for the creation to update the list
            new AddClientStage().showAndWait();
            updateList();
        });

        deleteBtn = new Button("Supprimer");
        deleteBtn.setDisable(true);
        deleteBtn.setOnAction(event -> {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Voulez-vous vraiment supprimer ce client ?", ButtonType.YES, ButtonType.NO);
            Optional<ButtonType> result = alert.showAndWait();
            if(result.isPresent()) {
                if(result.get() == ButtonType.YES) {
                    ownerWindow.getMapNode().getMap().getClients().remove(clientsTable.getSelectionModel().getSelectedItem());
                    updateList();
                }
            }
        });

        modifyBtn = new Button("Modifier...");
        modifyBtn.setDisable(true);
        modifyBtn.setOnAction(event -> {
            new ModifyClientStage(clientsTable.getSelectionModel().getSelectedItem(), clientsTable.getSelectionModel().getSelectedIndex()).showAndWait();
            updateList();
        });

        backBtn = new Button("Retour");
        backBtn.setOnAction(event -> close());

        buttonBar = new ButtonBar();

        buttonBar.getButtons().addAll(addBtn, modifyBtn, deleteBtn, backBtn);
        buttonBar.setButtonMinWidth(130);

        root.getChildren().add(buttonBar);
        AnchorPane.setRightAnchor(buttonBar, 10.0);
        AnchorPane.setBottomAnchor(buttonBar, 10.0);
    }

    private void updateList() {
        clients = ownerWindow.getMapNode().getMap().getClients();
        clientsTable.setItems(FXCollections.observableArrayList(clients));
    }

    protected Button getDeleteBtn() {
        return deleteBtn;
    }

    protected Button getModifyBtn() {
        return modifyBtn;
    }

    protected Button getAddBtn() {
        return addBtn;
    }

    public TableView<Client> getClientsTable() {
        return clientsTable;
    }
}
