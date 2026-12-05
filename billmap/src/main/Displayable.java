package main;

import javafx.scene.image.Image;
import strings.StringsHandler;

import java.util.ResourceBundle;

public interface Displayable {

    ResourceBundle strings = StringsHandler.getLocalStrings();
    Image icon = new Image("file:res/drawable/icon.png");
}
