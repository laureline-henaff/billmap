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
        if (key.equals("saveAs")) return "Save as...";
        if (key.equals("cancel")) return "Cancel";
        if (key.equals("close")) return "Close";
        if (key.equals("choose..")) return "Choose...";
        if (key.equals("choose")) return "Choose";
        if (key.equals("modify..")) return "Modify...";
        if (key.equals("modify")) return "Modify";
        if (key.equals("back")) return "Back";
        if (key.equals("validate")) return "Validate";

        //MainStage
        if (key.equals("custList")) return "See customers list";
        if (key.equals("bbList")) return "See billboards list";
        if (key.equals("changeMap")) return "Change map";


        //Errors
        if (key.equals("error")) return "Error";
        if (key.equals("imgNotFound")) return "Image cannot be found";
        if (key.equals("imgNotExisting")) return "The image of the map doesn't exist anymore !";
        if (key.equals("saveErr")) return "An error occurred while saving.";
        if (key.equals("loadErr")) return "An error occurred while loading the map";
        if (key.equals("telErr")) return "Phone number should look like : 0137689546";
        if (key.equals("mailErr")) return "Mail address should look like : john.doe@mail.com";
        if (key.equals("missDescrErr")) return "You must add a visual or textual description !";
        if (key.equals("descrErr")) return "Description must contain between 50 and 1000 characters. Now : ";
        if (key.equals("chooseCustErr")) return "You must choose a customer !";
        if (key.equals("chooseImg")) return "Choose an image";

        //Map
        if (key.equals("deleteMap")) return "Delete Map";
        if (key.equals("ignore")) return "Ignore";
        if (key.equals("newMap")) return "New map";
        if (key.equals("addMap...")) return "Add map...";
        if (key.equals("whatNameMap")) return "How would you like to name this map ?";

        //Billboard
        if (key.equals("deleteBb?")) return "Do you really want to delete this billboard ?";
        if (key.equals("deleteBb")) return "Delete billboard";
        if (key.equals("deleteBbTitle")) return "Delete Billboard";
        if (key.equals("addBb..")) return "Add billboard...";
        if (key.equals("addBb")) return "Add billboard";
        if (key.equals("modifyBb")) return "Modify billboard...";
        if (key.equals("price")) return "Price";
        if (key.equals("location")) return "Rental";
        if (key.equals("reference")) return "Reference";
        if (key.equals("duration")) return "Rental duration";
        if (key.equals("availability")) return "Availability";
        if (key.equals("tenant")) return "Tenant";
        if (key.equals("contentDescr")) return "Content description";
        if (key.equals("timeLeft")) return "Time left";
        if (key.equals("dates")) return "Dates";
        if (key.equals("days")) return "days";
        if (key.equals("bill")) return "Bill";
        if (key.equals("reserve")) return "Reserve";
        if (key.equals("renewRent")) return "Renew Rental";
        if (key.equals("cancelRent")) return "Cancel Rental";
        if (key.equals("modifRent")) return "Modify Rental";
        if (key.equals("renewRent?")) return "Do you really want to renew the rental ?";
        if (key.equals("reserveDaySlices")) return "Number of days to reserve (per slice)";
        if (key.equals("nbDaySlices")) return "Number of daily slices";
        if (key.equals("addDescr")) return "Add description of the content of the billboard";
        if (key.equals("addVisual")) return "Add a visual of your ad";
        if (key.equals("addRental")) return "Add rental";
        if (key.equals("billboardList")) return "billboards list";
        if (key.equals("startDate")) return "End date";
        if (key.equals("endDate")) return "Start date";
        if (key.equals("billboards")) return "Billboards";

        //Customer
        if (key.equals("name")) return "Name";
        if (key.equals("address")) return "Address";
        if (key.equals("mail")) return "Mail";
        if (key.equals("phone")) return "Phone";
        if (key.equals("newCust..")) return "New Customer...";
        if (key.equals("delCustomer?")) return "Do you really want to delete this customer ?";
        if (key.equals("addCust")) return "Add a customer";
        if (key.equals("manageCust")) return "Manage customers";
        if (key.equals("modifCust")) return "modify a customer";

        return null;
    }

    @Override
    public Enumeration<String> getKeys() {
        return null;
    }
}
