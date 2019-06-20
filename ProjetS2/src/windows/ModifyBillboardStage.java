package windows;

import main.Billboard;
import main.Main;

/**
 * This class allows a user to modify a billboard.
 * It extends AddBillboardStage to have the same structure.
 *
 * @author Louis Gaubert
 */

public class ModifyBillboardStage extends AddBillboardStage {


    /**
     * This is a constructor of the window.
     * It allows the user to see the window.
     * There is also all the action possible in this window.
     *
     * @param bls   is the window where we can find all existing billboard and open this window.
     * @param bb    is a billboard used to create a preset of the modify window.
     * @param index is the position of the billboard in the TableView.
     */
    public ModifyBillboardStage(BillboardListStage bls, Billboard bb, int index) {
        super(bls);
        setTarif(bb.getTarif());
        setAdresse(bb.getAdresse());
        setTDL(bb.getTrancheDureeLocation());

        getButtonValider().setDisable(false);
        getButtonValider().setOnAction(event -> {
            Billboard old;
            old = bb.clone();
            bb.setTarif(getTxtTarif());
            bb.setAdresse(getTxtAdresse());
            bb.setTrancheDureeLocation(getTxtTDL());
            Main.getMainStage().getMapNode().replaceBillboard(old, bb, index);
            bls.updateList(Main.getMainStage().getMapNode().getMap().getBillboards());
            this.close();
        });

    }

    /**
     * This is a constructor of the window.
     * It allows the user to see the window.
     * There is also all the action possible in this window.
     *
     * @param bb is a billboard used to create a preset of the modify window
     */
    public ModifyBillboardStage(Billboard bb) {
        super();
        setTarif(bb.getTarif());
        setAdresse(bb.getAdresse());
        setTDL(bb.getTrancheDureeLocation());

        getButtonValider().setDisable(false);
        getButtonValider().setOnAction(event -> {
            Billboard old;
            old = bb.clone();
            bb.setTarif(getTxtTarif());
            bb.setAdresse(getTxtAdresse());
            bb.setTrancheDureeLocation(getTxtTDL());
            Main.getMainStage().getMapNode().replaceBillboard(old, bb, Main.getMainStage().getMapNode().getMap().getBillboards().indexOf(bb));
            this.close();
        });
    }

}
