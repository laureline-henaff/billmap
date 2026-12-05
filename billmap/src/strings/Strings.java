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
        if (key.equals("title")) return "billmap";
        if (key.equals("file")) return "File";
        if (key.equals("edit")) return "Edit";
        if (key.equals("delete")) return "Delete";
        if (key.equals("save")) return "Save";
        if (key.equals("whatNameMap")) return "How would you like to name this map ?";
        if (key.equals("changeMap")) return "Change map";
        if (key.equals("cancel")) return "Cancel";
        if (key.equals("addMap...")) return "Add a map…";
        if(key.equals("close")) return "Close";
        if(key.equals("newMap")) return "New map";
        if (key.equals("map")) return "Map";
        if (key.equals("billboards")) return "Billboards";
        if (key.equals("clients")) return "Clients";
        if (key.equals("shortcuts")) return "Shortcuts";
        if (key.equals("addClient")) return "Add a client";
        if (key.equals("search")) return "Search a billboard, an address, a client…";
        if (key.equals("newBillboard")) return "New billboard";
        if (key.equals("available")) return "Available";
        if (key.equals("soonAvailable")) return "Available soon";
        if (key.equals("rented")) return "Rented";
        if (key.equals("rightClickHint")) return "Right-click the map to add a billboard";
        if (key.equals("noMap")) return "No map open";
        if (key.equals("zoomIn")) return "Zoom in";
        if (key.equals("zoomOut")) return "Zoom out";
        if (key.equals("addBillboardHere")) return "Add a billboard here";
        if (key.equals("deleteBillboard")) return "Delete the billboard";
        if (key.equals("billboardNo")) return "Billboard no.";
        if (key.equals("price")) return "Price";
        if (key.equals("minDuration")) return "Minimum duration";
        if (key.equals("days")) return "days";
        if (key.equals("client")) return "Client";
        if (key.equals("content")) return "Content";
        if (key.equals("amount")) return "Amount";
        if (key.equals("noPhoto")) return "No photo";
        if (key.equals("reserve")) return "Book this billboard";
        if (key.equals("renew")) return "Renew the rental";
        if (key.equals("modify")) return "Edit";
        if (key.equals("cancelRental")) return "Cancel the rental";
        if (key.equals("selectBillboard")) return "Select a billboard on the map";
        if (key.equals("selectBillboardHint")) return "Click a pin to see its details and manage its rental.";
        if (key.equals("open")) return "Open";
        if (key.equals("changeMapHint")) return "Open a saved map, or create one from an image.";
        if (key.equals("period")) return "Period";
        if (key.equals("cancelRentalHeader")) return "Cancel the rental of billboard #";
        if (key.equals("cancelRentalText")) return "The billboard will become available again. This cannot be undone.";
        if (key.equals("keepRental")) return "Keep the rental";

        return null;
    }

    @Override
    public Enumeration<String> getKeys() {
        return null;
    }

    @Override
    protected Set<String> handleKeySet() {
        return new HashSet<>(Arrays.asList("title", "file", "edit", "delete", "save", "whatNameMap", "changeMap", "cancel", "addMap...", "close", "newMap", "map", "billboards", "clients", "shortcuts", "addClient", "search", "newBillboard", "available", "soonAvailable", "rented", "rightClickHint", "noMap", "zoomIn", "zoomOut", "addBillboardHere", "deleteBillboard", "billboardNo", "price", "minDuration", "days", "client", "content", "amount", "noPhoto", "reserve", "renew", "modify", "cancelRental", "selectBillboard", "selectBillboardHint", "open", "changeMapHint", "period", "cancelRentalHeader", "cancelRentalText", "keepRental"));
    }
}
