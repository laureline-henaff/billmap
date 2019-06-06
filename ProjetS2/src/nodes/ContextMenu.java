package nodes;

import javafx.scene.Node;

public class ContextMenu extends javafx.scene.control.ContextMenu {
    private double posX;
    private double posY;

    public ContextMenu() {

    }

    @Override
    public void show(Node anchor, double screenX, double screenY) {
        super.show(anchor, screenX, screenY);
        posX = screenX;
        posY = screenY;
    }

    public double getPosX() {
        return posX;
    }

    public double getPosY() {
        return posY;
    }
}
