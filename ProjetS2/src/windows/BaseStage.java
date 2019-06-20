package windows;

import javafx.scene.image.Image;
import javafx.stage.Stage;
import strings.Strings;
import strings.StringsHandler;

import java.io.InputStream;

/**
 * Basic Stage that is overridden by all the other Stages of the application
 */
public class BaseStage extends Stage {
    private final InputStream iconUrl = getClass().getResourceAsStream("/raw/icon.png");
    private Image icon;

    /**
     * Strings for the application, in english or in french
     */
    protected Strings strings = StringsHandler.getLocalStrings();

    /**
     * Constructor for each Stage : the icon is set
     */
    public BaseStage() {
        icon = new Image(iconUrl);
        getIcons().add(icon);
    }
}
