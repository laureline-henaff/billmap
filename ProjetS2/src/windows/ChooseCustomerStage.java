package windows;

import main.Customer;

import java.util.ArrayList;

/**
 * Stage to choose a customer for a rental
 */
public class ChooseCustomerStage extends CustomerManagementStage {
    private Customer customer;

    /**
     * Constructor for a ChooseCustomerStage
     *
     * @param customers   the list of customers of the Map
     * @param ownerWindow the Stage that called this
     */
    public ChooseCustomerStage(ArrayList<Customer> customers, MainStage ownerWindow) {
        super(customers, ownerWindow);

        getButtonBar().getButtons().remove(getDeleteBtn());

        //Modify button becomes Choose button
        getModifyBtn().setText(strings.getString("choose"));
        getModifyBtn().setOnAction(event -> {
            customer = getClientsTable().getSelectionModel().getSelectedItem();
            close();
        });

        getClientsTable().setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                customer = getClientsTable().getSelectionModel().getSelectedItem();
                close();
            }
        });

    }

    /**
     * Choose a customer in this list and return it
     *
     * @return the chosen customer
     */
    public Customer chooseCustomer() {
        this.showAndWait();

        return customer;
    }
}
