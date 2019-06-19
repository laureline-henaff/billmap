package windows;

import javafx.scene.image.Image;
import javafx.stage.Stage;
import strings.Strings;
import strings.StringsHandler;

import java.net.URL;

public class BaseStage extends Stage {
    private final URL iconUrl = getClass().getResource("/raw/icon.png");
    private Image icon;
    protected Strings strings = StringsHandler.getLocalStrings();

    public BaseStage() {
        icon = new Image("file:" + iconUrl.getFile());
        getIcons().add(icon);
    }
}
