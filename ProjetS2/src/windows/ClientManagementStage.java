package windows;

import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import main.Client;
import main.Displayable;

import java.util.ArrayList;
import java.util.Optional;

/**
 * This window is the gate to all clients manipulations : add, modify, delete
 *
 * @author Yanis Buis
 */
public class ClientManagementStage extends Stage implements Displayable {
    private AnchorPane root;
    private TableView<Client> clientsTable;
    private ArrayList<Client> clients;
    private ButtonBar buttonBar;
    private Button addBtn;
    private Button deleteBtn;
    private Button modifyBtn;
    private Button backBtn;
    private MainStage ownerWindow;

    /**
     * Constructor for a Client Management Stage
     *
     * @param clients the list of Clients to display
     * @param owner   the window that called this
     */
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
        getIcons().add(icon);

        setScene(new Scene(root));
    }

    /**
     * Initialize the table that displays the Clients
     */
    private void initTable() {
        clientsTable = new TableView<>();
        TableColumn<Client, String> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Client, String> nameCol = new TableColumn<>(strings.getString("name"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Client, String> addrCol = new TableColumn<>(strings.getString("address"));
        addrCol.setCellValueFactory(new PropertyValueFactory<>("adresse"));

        TableColumn<Client, String> mailCol = new TableColumn<>(strings.getString("mail"));
        mailCol.setCellValueFactory(new PropertyValueFactory<>("mail"));

        TableColumn<Client, String> telCol = new TableColumn<>(strings.getString("phone"));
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

        clientsTable.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                if (clientsTable.getSelectionModel().getSelectedIndex() != -1)
                    openModify();
            }
        });

        root.getChildren().add(clientsTable);
        AnchorPane.setLeftAnchor(clientsTable, 0.0);
        AnchorPane.setTopAnchor(clientsTable, 0.0);
        AnchorPane.setRightAnchor(clientsTable, 0.0);
        AnchorPane.setBottomAnchor(clientsTable, 50.0);
    }

    /**
     * Initialize the Buttons of the Stage
     */
    private void setButtons() {
        addBtn = new Button(strings.getString("newCust.."));
        addBtn.setOnAction(event -> {
            //Let the user create a new Client and wait for the creation to update the list
            new AddClientStage().showAndWait();
            updateList();
        });

        deleteBtn = new Button(strings.getString("delete"));
        deleteBtn.setDisable(true);
        deleteBtn.setOnAction(event -> {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION, strings.getString("delCustomer?"), ButtonType.YES, ButtonType.NO);
            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent()) {
                if (result.get() == ButtonType.YES) {
                    ownerWindow.getMapNode().getMap().getClients().remove(clientsTable.getSelectionModel().getSelectedItem());
                    updateList();
                }
            }
        });

        modifyBtn = new Button(strings.getString("modify.."));
        modifyBtn.setDisable(true);
        modifyBtn.setOnAction(event -> {
            openModify();
        });

        backBtn = new Button(strings.getString("back"));
        backBtn.setOnAction(event -> close());

        buttonBar = new ButtonBar();

        buttonBar.getButtons().addAll(addBtn, modifyBtn, deleteBtn, backBtn);
        buttonBar.setButtonMinWidth(130);

        root.getChildren().add(buttonBar);
        AnchorPane.setRightAnchor(buttonBar, 10.0);
        AnchorPane.setBottomAnchor(buttonBar, 10.0);
    }

    /**
     * Update the list of Clients and its display in the TableView
     */
    private void updateList() {
        clients = ownerWindow.getMapNode().getMap().getClients();
        clientsTable.setItems(FXCollections.observableArrayList(clients));
    }

    /**
     * Open the ModifyClientStage with the selected Client
     *
     * @see ModifyClientStage
     */
    private void openModify() {
        new ModifyClientStage(clientsTable.getSelectionModel().getSelectedItem(), clientsTable.getSelectionModel().getSelectedIndex()).showAndWait();
        updateList();
    }

    public ButtonBar getButtonBar() {
        return buttonBar;
    }

    /**
     * Gets the delete Button
     *
     * @return the Button to delete a Client
     */
    protected Button getDeleteBtn() {
        return deleteBtn;
    }

    /**
     * Gets the Modify Button
     *
     * @return the Button to modify a Client
     */
    protected Button getModifyBtn() {
        return modifyBtn;
    }

    /**
     * Gets the Add Button
     *
     * @return the Button to add a Client
     */
    protected Button getAddBtn() {
        return addBtn;
    }

    /**
     * Gets the TableView that contains the Clients
     *
     * @return the TableView of this Stage
     */
    public TableView<Client> getClientsTable() {
        return clientsTable;
    }
}
