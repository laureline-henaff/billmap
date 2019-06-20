package windows;

import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import main.Customer;

import java.util.ArrayList;
import java.util.Optional;

/**
 * This window is the gate to all customers manipulations : add, modify, delete
 *
 * @author Yanis Buis
 */
public class CustomerManagementStage extends BaseStage {
    private AnchorPane root;
    private TableView<Customer> clientsTable;
    private ArrayList<Customer> customers;
    private ButtonBar buttonBar;
    private Button addBtn;
    private Button deleteBtn;
    private Button modifyBtn;
    private Button backBtn;
    private MainStage ownerWindow;

    /**
     * Constructor for a Customer Management Stage
     *
     * @param customers the list of Clients to display
     * @param owner     the window that called this
     */
    public CustomerManagementStage(ArrayList<Customer> customers, MainStage owner) {
        this.customers = customers;
        ownerWindow = owner;
        setTitle(strings.getString("manageCust"));
        initModality(Modality.APPLICATION_MODAL);
        setMinWidth(800);
        setMinHeight(500);
        setResizable(false);
        root = new AnchorPane();
        initTable();
        setButtons();

        setScene(new Scene(root));
    }

    /**
     * Initialize the table that displays the Clients
     */
    private void initTable() {
        clientsTable = new TableView<>();

        //Create the columns and add them to the TableView
        TableColumn<Customer, String> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Customer, String> nameCol = new TableColumn<>(strings.getString("name"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Customer, String> addrCol = new TableColumn<>(strings.getString("address"));
        addrCol.setCellValueFactory(new PropertyValueFactory<>("adresse"));

        TableColumn<Customer, String> mailCol = new TableColumn<>(strings.getString("mail"));
        mailCol.setCellValueFactory(new PropertyValueFactory<>("mail"));

        TableColumn<Customer, String> telCol = new TableColumn<>(strings.getString("phone"));
        telCol.setCellValueFactory(new PropertyValueFactory<>("telephone"));

        TableColumn<Customer, Integer> nBillboardsCol = new TableColumn<>(strings.getString("billboards"));
        nBillboardsCol.setCellValueFactory(new PropertyValueFactory<>("nBillboards"));

        clientsTable.getColumns().addAll(idCol, nameCol, addrCol, mailCol, telCol, nBillboardsCol);

        clientsTable.setItems(FXCollections.observableArrayList(customers));

        //Enable or disable buttons when selecting or deselecting a customer
        clientsTable.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (clientsTable.getSelectionModel().getSelectedIndex() != -1) {
                modifyBtn.setDisable(false);
                deleteBtn.setDisable(false);
            } else {
                modifyBtn.setDisable(true);
                deleteBtn.setDisable(true);
            }
        });

        //Open modify customer stage when double-clicking on a customer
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
            //Let the user create a new Customer and wait for the creation to update the list
            new AddCustomerStage().showAndWait();
            updateList();
        });

        deleteBtn = new Button(strings.getString("delete"));
        deleteBtn.setDisable(true);
        deleteBtn.setOnAction(event -> {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION, strings.getString("delCustomer?"), ButtonType.YES, ButtonType.NO);
            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent()) {
                if (result.get() == ButtonType.YES) {
                    ownerWindow.getMapNode().getMap().getCustomers().remove(clientsTable.getSelectionModel().getSelectedItem());
                    updateList();
                }
            }
        });

        modifyBtn = new Button(strings.getString("modify.."));
        modifyBtn.setDisable(true);
        modifyBtn.setOnAction(event -> openModify());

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
        customers = ownerWindow.getMapNode().getMap().getCustomers();
        clientsTable.setItems(FXCollections.observableArrayList(customers));
    }

    /**
     * Open the ModifyCustomerStage with the selected Customer
     *
     * @see ModifyCustomerStage
     */
    private void openModify() {
        new ModifyCustomerStage(clientsTable.getSelectionModel().getSelectedItem(), clientsTable.getSelectionModel().getSelectedIndex()).showAndWait();
        updateList();
    }

    public ButtonBar getButtonBar() {
        return buttonBar;
    }

    /**
     * Gets the delete Button
     *
     * @return the Button to delete a Customer
     */
    protected Button getDeleteBtn() {
        return deleteBtn;
    }

    /**
     * Gets the Modify Button
     *
     * @return the Button to modify a Customer
     */
    protected Button getModifyBtn() {
        return modifyBtn;
    }

    /**
     * Gets the Add Button
     *
     * @return the Button to add a Customer
     */
    protected Button getAddBtn() {
        return addBtn;
    }

    /**
     * Gets the TableView that contains the Clients
     *
     * @return the TableView of this Stage
     */
    public TableView<Customer> getClientsTable() {
        return clientsTable;
    }
}
