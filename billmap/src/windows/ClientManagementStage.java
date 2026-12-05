package windows;

import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import main.Client;
import nodes.Ui;

import java.util.ArrayList;

/**
 * This window is the gate to all clients manipulations : add, modify, delete
 *
 * @author Yanis Buis
 */
public class ClientManagementStage extends Stage {
    private BorderPane root;
    private Label count;
    private TableView<Client> clientsTable;
    private ArrayList<Client> clients;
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
        setResizable(false);
        initTable();
        setButtons();

        count = new Label();
        root = Ui.dialog("Clients", count, clientsTable, addBtn, Ui.spacer(), modifyBtn, deleteBtn, backBtn);
        updateCount();
        setScene(new Scene(root, 900, 560));
        Ui.style(getScene());
    }

    private void initTable() {
        clientsTable = new TableView<>();
        //TODO: translate all
        TableColumn<Client, String> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        idCol.setMaxWidth(80);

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

        clientsTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        clientsTable.setPlaceholder(new Label("Aucun client pour l'instant. Ajoutez-en un avec « Nouveau client »."));
    }

    private void setButtons() {
        addBtn = new Button("Nouveau client");
        addBtn.getStyleClass().add("primary");
        addBtn.setOnAction(event -> {
            //Let the user create a new Client and wait for the creation to update the list
            new AddClientStage().showAndWait();
            updateList();
        });

        deleteBtn = new Button("Supprimer");
        deleteBtn.getStyleClass().add("danger");
        deleteBtn.setDisable(true);
        deleteBtn.setOnAction(event -> {
            ownerWindow.getMapNode().getMap().getClients().remove(clientsTable.getSelectionModel().getSelectedItem());
            updateList();
        });

        modifyBtn = new Button("Modifier...");
        modifyBtn.setDisable(true);
        modifyBtn.setOnAction(event -> {
            new ModifyClientStage(clientsTable.getSelectionModel().getSelectedItem(), clientsTable.getSelectionModel().getSelectedIndex()).showAndWait();
            updateList();
        });

        backBtn = new Button("Fermer");
        backBtn.setCancelButton(true);
        backBtn.setOnAction(event -> close());

    }

    private void updateList() {
        clients = ownerWindow.getMapNode().getMap().getClients();
        clientsTable.setItems(FXCollections.observableArrayList(clients));
        updateCount();
    }

    private void updateCount() {
        int n = clients.size();
        count.setText(n == 0 ? "Aucun client sur cette carte." : n + (n > 1 ? " clients" : " client") + " sur cette carte.");
    }
}
