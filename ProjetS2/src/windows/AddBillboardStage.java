package windows;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import main.Billboard;
import main.Displayable;
import main.Main;

public class AddBillboardStage extends Stage implements Displayable {

    /**
     * This a window which allows the user to create a new billboard.
     *
     * @author Gaubert Louis
     */
    private AnchorPane root;
    private Label lblAdresse = new Label("Adresse *");
    private Label lblTarif = new Label("Tarif");
    private Label lblTDL = new Label("Nombre de jours à réserver (par tranche)");
    private TextField txtAdresse = new TextField();
    private Spinner<Double> txtTarif = new Spinner<>(1.0, 10000.0, 1.0, 1.0);
    private Spinner<Integer> txtTDL = new Spinner<>(1, 30, 1, 1);
    private ButtonBar bnBar = new ButtonBar();
    private Button bnValider = new Button("Valider");
    private Button bnAnnuler = new Button("Annuler");
    private Billboard billboard;
    private BillboardListStage billboardLS;


    /**
     * Constructor for an AddBillboardStage
     */
    public AddBillboardStage() {
        setTitle("Ajouter un panneau");
        root = new AnchorPane();
        setButtons();
        setFields();
        setScene(new Scene(root));
        setWidth(350);
        setHeight(300);
        setResizable(false);
        initModality(Modality.APPLICATION_MODAL);
        getIcons().add(icon);

        txtAdresse.setOnKeyReleased(event -> griserValider());

    }

    /**
     * Constructor for an AddBillboardStage opened from a BillboardListStage
     *
     * @param bls the BillboardListStage that opened this window
     */
    public AddBillboardStage(BillboardListStage bls) {
        this();
        billboardLS = bls;

        bnValider.setOnAction(event -> {
            billboard = new Billboard(txtTarif.getValue(), txtAdresse.getText(), txtTDL.getValue());
            billboardLS.close();
            close();
        });
    }

    /**
     * Initialize the buttons of this Stage
     */
    private void setButtons() {
        griserValider();
        bnValider.setOnAction(event -> {
            billboard = new Billboard(getTxtTarif(), getTxtAdresse(), getTxtTDL());
            close();
        });
        bnAnnuler = new Button("Annuler");
        bnAnnuler.setOnAction(event -> close());

        bnBar.getButtons().addAll(bnAnnuler, bnValider);
        root.getChildren().add(bnBar);
        AnchorPane.setBottomAnchor(bnBar, 10.0);
        AnchorPane.setRightAnchor(bnBar, 10.0);
    }

    /**
     * Initialize the Text Fields of this Stage
     */
    private void setFields() {

        AnchorPane.setTopAnchor(lblAdresse, 10.0);
        AnchorPane.setTopAnchor(txtAdresse, 30.0);
        AnchorPane.setTopAnchor(lblTarif, 80.0);
        AnchorPane.setTopAnchor(txtTarif, 100.0);
        AnchorPane.setTopAnchor(lblTDL, 150.0);
        AnchorPane.setTopAnchor(txtTDL, 170.0);

        AnchorPane.setLeftAnchor(lblAdresse, 20.0);
        AnchorPane.setLeftAnchor(txtAdresse, 20.0);
        AnchorPane.setLeftAnchor(lblTarif, 20.0);
        AnchorPane.setLeftAnchor(txtTarif, 20.0);
        AnchorPane.setLeftAnchor(lblTDL, 20.0);
        AnchorPane.setLeftAnchor(txtTDL, 20.0);

        root.getChildren().addAll(lblAdresse, lblTarif, lblTDL, txtAdresse, txtTarif, txtTDL);
    }

    public Billboard addBillboard() {
        this.showAndWait();
        if (billboardLS != null && billboard != null) {
            Main.setBbToAdd(billboard);
        }

        return billboard;
    }

    public void griserValider() {
        if (txtAdresse.getText().isEmpty()) {
            bnValider.setDisable(true);
        } else {
            bnValider.setDisable(false);
        }

    }

    // All setters for the ModifyBillboardStage.
    public void setTarif(double tar) {
        txtTarif.getValueFactory().setValue(tar);
    }

    public void setAdresse(String adr) {
        txtAdresse.setText(adr);
        ;
    }

    public void setTDL(int tdl) {
        txtTDL.getValueFactory().setValue(tdl);
    }

    // All getters for the ModifyBillboardStage.
    public Button getButtonValider() {
        return bnValider;
    }

    public Double getTxtTarif() {
        return txtTarif.getValue();
    }

    public String getTxtAdresse() {
        return txtAdresse.getText();
    }

    public int getTxtTDL() {
        return txtTDL.getValue();
    }

}
