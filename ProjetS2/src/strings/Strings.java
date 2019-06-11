package strings;

import java.util.Enumeration;
import java.util.ResourceBundle;

/**
 * Strings for the english version of the application
 *
 * @author Yanis Buis
 */
public class Strings extends ResourceBundle {

    public Strings() {

    }

    /**
     * Set all the strings that should be translated
     *
     * @param key the key of the String to get
     * @return the value bound to the key
     */
    @Override
    protected Object handleGetObject(String key) {
        if (key.equals("title")) return "Billboards Management";
        if (key.equals("file")) return "File";
        if (key.equals("edit")) return "Edit";
        if (key.equals("delete")) return "Delete";
        if (key.equals("save")) return "Save";
        if (key.equals("whatNameMap")) return "How would you like to name this map ?";
        if (key.equals("changeMap")) return "Change map";
        if (key.equals("cancel")) return "Cancel";
        if (key.equals("addMap...")) return "Add map...";
        if (key.equals("close")) return "Close";
        if (key.equals("newMap")) return "New map";

        return null;
    }

    @Override
    public Enumeration<String> getKeys() {
        return null;
    }
}
