package nodes;

import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.SVGPath;

import java.net.URL;

/**
 * Shared helpers for the look of the application: stylesheet and icons.
 */
public final class Ui {
    public static final String ICON_MAP = "M9 4L3 6v14l6-2 6 2 6-2V4l-6 2-6-2zM9 4v14M15 6v14";
    public static final String ICON_BILLBOARD = "M4.5 4h15A1.5 1.5 0 0 1 21 5.5v8a1.5 1.5 0 0 1-1.5 1.5h-15A1.5 1.5 0 0 1 3 13.5v-8A1.5 1.5 0 0 1 4.5 4zM8 15v5M16 15v5";
    public static final String ICON_CLIENTS = "M9 4.5a3.5 3.5 0 1 1 0 7a3.5 3.5 0 1 1 0-7zM2.5 20a6.5 6.5 0 0 1 13 0M16 4.5a3.5 3.5 0 0 1 0 7M18 14a6 6 0 0 1 3.5 6";
    public static final String ICON_SEARCH = "M11 4a7 7 0 1 1 0 14a7 7 0 1 1 0-14zM20 20l-3.5-3.5";
    public static final String ICON_CHEVRON = "M6 9l6 6 6-6";
    public static final String ICON_PIN = "M12 21s-7-6.2-7-11.5A7 7 0 0 1 19 9.5C19 14.8 12 21 12 21zM12 7a2.5 2.5 0 1 1 0 5a2.5 2.5 0 1 1 0-5z";
    public static final String ICON_PHOTO = "M5 5h14a2 2 0 0 1 2 2v10a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2V7a2 2 0 0 1 2-2zM9 8.2a1.8 1.8 0 1 1 0 3.6a1.8 1.8 0 1 1 0-3.6zM21 16l-5-5-8 8";

    private static final URL STYLESHEET = Ui.class.getResource("/styles/billmap.css");

    private Ui() {
    }

    /**
     * Apply the billmap stylesheet to a scene
     *
     * @param scene the scene to style
     */
    public static void style(Scene scene) {
        if (STYLESHEET != null)
            scene.getStylesheets().add(STYLESHEET.toExternalForm());
    }

    /**
     * Apply the billmap stylesheet to an alert or a dialog
     */
    public static void style(javafx.scene.control.DialogPane pane) {
        if (STYLESHEET != null)
            pane.getStylesheets().add(STYLESHEET.toExternalForm());
    }

    /**
     * Create a stroke icon drawn on a 24x24 grid
     *
     * @param path the SVG path of the icon
     * @return the icon, styled by the "icon" CSS class
     */
    public static SVGPath icon(String path) {
        SVGPath icon = new SVGPath();
        icon.setContent(path);
        icon.getStyleClass().add("icon");
        return icon;
    }

    /**
     * Layout shared by the secondary windows: a title, a content and a bar of buttons at the bottom
     *
     * @param title    the title shown at the top of the window
     * @param subtitle a short explanation under the title, or null
     * @param content  the content of the window
     * @param footer   the buttons of the bottom bar; use {@link #spacer()} to push the next ones to the right
     * @return the root of the window
     */
    public static BorderPane dialog(String title, Label subtitle, Node content, Node... footer) {
        Label titleLbl = new Label(title);
        titleLbl.getStyleClass().add("dialog-title");
        VBox header = new VBox(titleLbl);
        header.getStyleClass().add("dialog-header");
        if (subtitle != null) {
            subtitle.getStyleClass().add("muted");
            subtitle.setWrapText(true);
            header.getChildren().add(subtitle);
        }

        StackPane body = new StackPane(content);
        body.getStyleClass().add("dialog-content");

        HBox bar = new HBox(footer);
        bar.getStyleClass().add("dialog-footer");

        BorderPane root = new BorderPane(body, header, null, bar, null);
        root.getStyleClass().add("dialog");
        return root;
    }

    /**
     * @return an empty space that grows, to separate the buttons of a bar
     */
    public static Region spacer() {
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        return spacer;
    }
}
