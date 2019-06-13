package windows;

import javafx.scene.Node;
import javafx.stage.Stage;
import main.Billboard;
import main.Displayable;
import main.Main;
import nodes.BillboardCircle;
import nodes.MapNode;

public class ModifyBillboardStage extends AddBillboardStage implements Displayable{
	
	public ModifyBillboardStage(BillboardListStage bls, Billboard bb, int index){
		super(bls);
		setTarif(bb.getTarif());
		setAdresse(bb.getAdresse());
		setTDL(bb.getTrancheDureeLocation());
		
		getButtonValider().setOnAction( event -> {
			MapNode mapN = Main.getMainStage().getMapNode();
			for(Node n : mapN.getChildren()){
				if(n instanceof BillboardCircle){
					if(((BillboardCircle)n).getBillboard() == bb){
						mapN.removeBillboard((BillboardCircle)n);
						bb.setTarif(getTxtTarif());
						bb.setAdresse(getTxtAdresse());
						bb.setTrancheDureeLocation(getTxtTDL());
						mapN.addBillboard(bb, bb.getPosX(), bb.getPosY());
						this.close();
					}
				}
					
			}
		});
		
	}

}
