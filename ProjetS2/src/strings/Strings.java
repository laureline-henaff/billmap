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
        //Basic
        if (key.equals("title")) return "Billboards Management";
        if (key.equals("file")) return "File";
        if (key.equals("edit")) return "Edit";
        if (key.equals("delete")) return "Delete";
        if (key.equals("save")) return "Save";
        if (key.equals("cancel")) return "Cancel";
        if (key.equals("close")) return "Close";
        if (key.equals("choose..")) return "Choose...";
        if (key.equals("choose")) return "Choose";
        if (key.equals("modify..")) return "Modify...";
        if (key.equals("back")) return "Back";

        //MainStage
        if (key.equals("")) return "";


        //Errors
        if (key.equals("error")) return "Error";
        if (key.equals("imgNotFound")) return "Image cannot be found";
        if (key.equals("saveErr")) return "An error occurred while saving.";

        //Map
        if (key.equals("deleteMap")) return "Delete Map";
        if (key.equals("ignore")) return "Ignore";
        if (key.equals("newMap")) return "New map";
        if (key.equals("addMap...")) return "Add map...";
        if (key.equals("whatNameMap")) return "How would you like to name this map ?";
        if (key.equals("changeMap")) return "Change map";

        //Billboard
        if (key.equals("deleteBb?")) return "Do you really want to delete this billboard ?";
        if (key.equals("deleteBb")) return "Delete billboard";
        if (key.equals("deleteBbTitle")) return "Delete Billboard";
        if (key.equals("addBb..")) return "Add billboard...";
        if (key.equals("price")) return "Price";
        if (key.equals("location")) return "Location";
        if (key.equals("reference")) return "Reference";
        if (key.equals("reserve")) return "Reserve";
        if (key.equals("renewRent")) return "Renew Rental";
        if (key.equals("cancelRent")) return "Cancel Rental";
        if (key.equals("modifRent")) return "Modify Rental";

        //Customer
        if (key.equals("name")) return "Name";
        if (key.equals("address")) return "Address";
        if (key.equals("mail")) return "Mail";
        if (key.equals("phone")) return "Phone";
        if (key.equals("newCust..")) return "New Customer...";
        if (key.equals("delCustomer?")) return "Do you really want to delete this customer ?";

        return null;
    }

    @Override
    public Enumeration<String> getKeys() {
        return null;
    }
}
