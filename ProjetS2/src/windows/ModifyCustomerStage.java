package windows;

import main.Customer;
import main.Main;

/**
 * This window allows the user to modify an existing client.
 *
 * @author Yanis Buis
 */
public class ModifyCustomerStage extends AddCustomerStage {

    /**
     * Constructor for a Stage to modify a Customer
     *
     * @param customer the Customer to modify
     * @param index    the index of the Customer in the List where it is stored
     */
    public ModifyCustomerStage(Customer customer, int index) {
        setTitle(strings.getString("modifCust"));

        setName(customer.getName());
        setAddress(customer.getAdresse());
        setMail(customer.getMail());
        setPhone(customer.getTelephone());

        getOkBtn().setOnAction(event -> {
            Customer newCustomer = new Customer(getName(), getAddress(), getMail(), getPhone());
            Main.getMainStage().getMapNode().getMap().getCustomers().remove(customer);
            Main.getMainStage().getMapNode().getMap().getCustomers().add(index, newCustomer);
            close();
        });
    }
}
