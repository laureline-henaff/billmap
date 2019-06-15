package windows;

import main.Customer;

import java.util.ArrayList;

public class ChooseCustomerStage extends CustomerManagementStage {
    private Customer customer;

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

    public Customer chooseClient() {
        this.showAndWait();

        return customer;
    }
}
