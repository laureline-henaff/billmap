package nodes;

import javafx.scene.Cursor;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import main.Billboard;

import java.util.concurrent.TimeUnit;

/**
 * Class to display a billboard on a map
 *
 * @author Yanis Buis
 */
public class BillboardCircle extends Circle {
    private Billboard billboard;
    private final Color PAS_OK = Color.RED;
    private final Color BIENTOT_OK = Color.YELLOW;
    private final Color OK = Color.GREEN;
    private BillboardMenu menu;


    public BillboardCircle(Billboard billboard) {
        this.billboard = billboard;

        //Set color in function of the availability of the billboard
        switch (billboard.getAvailable()) {
            case 1:
                this.setFill(OK);
                break;
            case 0:
                this.setFill(BIENTOT_OK);
                break;
            case -1:
                this.setFill(PAS_OK);
                break;
        }

        this.setRadius(20);
        this.setCursor(Cursor.HAND);
        handleClicks();
    }

    public Billboard getBillboard() {
        return billboard;
    }

    private void handleClicks() {
        this.setOnMouseClicked(mouseEvent -> {
            AnchorPane root = (AnchorPane) getScene().getRoot();
            if (root.getChildren().contains(menu)) {
                menu.playHideAnim();
                try {
                    TimeUnit.MILLISECONDS.sleep(500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                //root.getChildren().remove(menu);
            } else {
                menu = new BillboardMenu(billboard);
                menu.setPrefHeight(500);
                menu.setPrefWidth(100);
                root.getChildren().add(menu);
                AnchorPane.setBottomAnchor(menu, 0.0);
                AnchorPane.setTopAnchor(menu, 25.0);
                menu.layoutXProperty().set(getScene().getWidth());
                menu.playShowAnim();
            }
        });
    }
}
