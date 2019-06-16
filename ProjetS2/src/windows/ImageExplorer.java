package windows;

import javafx.stage.FileChooser;
import javafx.stage.Window;
import main.Displayable;

import java.io.File;

/**
 * This class calls a <code>FileChooser</code> to search for an Image.
 *
 * @author Yanis Buis
 * @see FileChooser
 * @see MapChanger
 * @see main.Billboard
 */
public class ImageExplorer implements Displayable {
    private FileChooser fileChooser;
    private final FileChooser.ExtensionFilter imageFilter = new FileChooser.ExtensionFilter("Image", "*.jpg", "*.jpeg", "*.png", "*.gif", "*.webm");

    /**
     * Constructor for the ImageExplorer. Sets the title and the extension filter.
     */
    public ImageExplorer() {
        fileChooser = new FileChooser();
        fileChooser.setTitle(strings.getString("chooseImg"));
        fileChooser.getExtensionFilters().add(imageFilter);
    }

    /**
     * This method shows the <code>FileChooser</code> to choose an image.
     *
     * @param ownerWindow the window that called this
     * @return the chosen <code>File</code>, null if nothing selected
     */
    public File showOpenDialog(Window ownerWindow) {
        return fileChooser.showOpenDialog(ownerWindow);
    }
}
