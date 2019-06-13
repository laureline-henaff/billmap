package windows;

import main.Client;

import java.util.ArrayList;

public class ChooseClientStage extends ClientManagementStage {
    private Client client;

    public ChooseClientStage(ArrayList<Client> clients, MainStage ownerWindow) {
        super(clients, ownerWindow);

        getButtonBar().getButtons().remove(getDeleteBtn());

        //Modify button becomes Choose button
        getModifyBtn().setText(strings.getString("choose"));
        getModifyBtn().setOnAction(event -> {
            client = getClientsTable().getSelectionModel().getSelectedItem();
            close();
        });

        getClientsTable().setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                client = getClientsTable().getSelectionModel().getSelectedItem();
                close();
            }
        });

    }

    public Client chooseClient() {
        this.showAndWait();

        return client;
    }
}
