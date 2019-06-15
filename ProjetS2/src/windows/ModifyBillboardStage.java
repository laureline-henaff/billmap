package windows;

import main.Billboard;
import main.Displayable;
import main.Main;

public class ModifyBillboardStage extends AddBillboardStage implements Displayable {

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
