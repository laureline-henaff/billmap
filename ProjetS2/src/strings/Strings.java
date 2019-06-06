package strings;

import java.util.*;

/**
 * Strings for the english version of the application
 *
 * @author Yanis Buis
 */
public class Strings extends ResourceBundle {

    public Strings() {

    }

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
        if(key.equals("close")) return "Close";
        if(key.equals("newMap")) return "New map";

        return null;
    }

    @Override
    public Enumeration<String> getKeys() {
        return null;
    }

    @Override
    protected Set<String> handleKeySet() {
        return new HashSet<>(Arrays.asList("title", "file", "edit", "delete", "save", "whatNameMap", "changeMap", "cancel", "addMap..."));
    }
}
