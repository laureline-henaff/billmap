package windows;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.layout.AnchorPane;
import main.Client;

import java.util.ArrayList;

public class ListeClients extends ClientManagementStage {
    private Client client;

    public ListeClients(ArrayList<Client> clients, MainStage ownerWindow) {
        super(clients, ownerWindow);

        ((AnchorPane) getScene().getRoot()).getChildren().remove(getDeleteBtn());
        ((AnchorPane) getScene().getRoot()).getChildren().remove(getModifyBtn());

        getAddBtn().setText("Choisir");
        getAddBtn().setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {

            }
        });
    }

    public Client chooseClient() {
        client = null;
        getAddBtn().setOnAction(event -> {
            client = getClientsTable().getSelectionModel().getSelectedItem();
            close();
        });

        return client;
    }
}
