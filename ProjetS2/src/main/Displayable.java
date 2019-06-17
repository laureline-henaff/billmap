package main;

import javafx.scene.image.Image;
import strings.StringsHandler;

import java.util.ResourceBundle;

/**
 * Interface that must be implemented by every Class that displays text or that is a Window
 *
 * @author Yanis Buis
 * @see javafx.stage.Stage
 * @see ResourceBundle
 * @see Image
 */
public interface Displayable {

    ResourceBundle strings = StringsHandler.getLocalStrings();
    Image icon = new Image("file:res/raw/icon.jpg");
}
