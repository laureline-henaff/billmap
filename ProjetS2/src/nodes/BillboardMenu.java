package nodes;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import main.Billboard;

public class BillboardMenu extends Pane {
    private Billboard billboard;
    private Label priceLabel;

    public BillboardMenu(Billboard billboard) {
        this.billboard = billboard;
        this.setStyle("-fx-background-color: white");

        priceLabel = new Label(Double.toString(billboard.getPrice()));
        this.getChildren().add(priceLabel);
    }

    public void setBillboard(Billboard billboard) {
        this.billboard = billboard;
    }

    public void playShowAnim() {
        KeyValue kv = new KeyValue(this.layoutXProperty(), getScene().getWidth() - this.getPrefWidth());
        KeyFrame kf = new KeyFrame(Duration.millis(500), kv);
        Timeline timeline = new Timeline(kf);
        timeline.play();
    }

    public void playHideAnim() {
        KeyValue keyValue = new KeyValue(this.layoutXProperty(), getScene().getWidth());
        System.out.println(layoutXProperty());
        System.out.println(getScene().getWidth());
        KeyFrame keyFrame = new KeyFrame(Duration.millis(500), keyValue);
        Timeline timeline = new Timeline(keyFrame);
        timeline.play();
        timeline.setOnFinished(event -> ((AnchorPane) getParent()).getChildren().remove(this));
    }
}
