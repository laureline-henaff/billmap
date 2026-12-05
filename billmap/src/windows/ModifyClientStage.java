package windows;

import main.Client;
import main.Main;

/**
 * This window allows the user to modify an existing client.
 *
 * @author Yanis Buis
 */
public class ModifyClientStage extends AddClientStage {

    public ModifyClientStage(Client client, int index) {
        setHeading("Modifier un client");
        getOkBtn().setText("Enregistrer");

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
        //The fields are already filled
        getOkBtn().setDisable(false);
    }
}
