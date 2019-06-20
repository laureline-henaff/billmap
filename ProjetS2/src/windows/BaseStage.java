package windows;

import javafx.scene.image.Image;
import javafx.stage.Stage;
import strings.Strings;
import strings.StringsHandler;

import java.io.InputStream;

public class BaseStage extends Stage {
    private final InputStream iconUrl = getClass().getResourceAsStream("/raw/icon.png");
    private Image icon;
    protected Strings strings = StringsHandler.getLocalStrings();

    public BaseStage() {
        icon = new Image(iconUrl);
        getIcons().add(icon);
    }
}
