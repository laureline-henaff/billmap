package windows;

import main.Client;
import main.Main;

/**
 * This window allows the user to modify an existing client.
 *
 * @author Yanis Buis
 */
public class ModifyClientStage extends AddClientStage {

    /**
     * Constructor for a Stage to modify a Client
     *
     * @param client the Client to modify
     * @param index  the index of the Client in the List where it is stored
     */
    public ModifyClientStage(Client client, int index) {
        setTitle("Modifier un client");

        setName(client.getName());
        setAddress(client.getAdresse());
        setMail(client.getMail());
        setPhone(client.getTelephone());

        getOkBtn().setOnAction(event -> {
            Client newClient = new Client(getName(), getAddress(), getMail(), getPhone());
            Main.getMainStage().getMapNode().getMap().getClients().remove(client);
            Main.getMainStage().getMapNode().getMap().getClients().add(index, newClient);
            close();
        });
    }
}
