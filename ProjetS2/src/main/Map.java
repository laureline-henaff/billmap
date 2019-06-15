package main;

import javafx.scene.control.Alert;
import javafx.stage.Modality;

import java.io.*;
import java.util.ArrayList;

/**
 * Class to represent a Map containing Billboards, to show in a MapNode
 *
 * @author Yanis Buis
 * @see Billboard
 * @see nodes.MapNode
 */
public class Map implements Serializable {
    private ArrayList<Billboard> billboards;
    private File file;
    private String imagePath;
    private ArrayList<Customer> customers;

    /**
     * Constructor to use when creating a new Map.
     *
     * @param imagePath The path of the image to show on the background of the MapNode
     */
    public Map(String imagePath) {
        this.imagePath = imagePath;
        billboards = new ArrayList<>();
        customers = new ArrayList<>();
    }

    /**
     * Get the path of the image of this Map
     *
     * @return the path of the image of this Map
     */
    public String getImagePath() {
        return imagePath;
    }

    /**
     * Get the list of Billboards that are on this Map
     *
     * @return a list of Billboards
     */
    public ArrayList<Billboard> getBillboards() {
        return billboards;
    }

    /**
     * Creates a map from a file. This file must contain a Serialized Map, else an error will occur.
     *
     * @param file the file to get the Map from
     * @return a previously saved Map
     */
    public static Map fromFile(File file) {
        try {
            FileInputStream fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis);
            Map map = (Map) ois.readObject();
            ois.close();
            return map;
        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Erreur lors du chargement de la carte"); //TODO: translate
            alert.initModality(Modality.APPLICATION_MODAL);
            alert.show();
            return null;
        } catch (ClassNotFoundException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Erreur lors du chargement de la carte. Votre fichier pourrait être corrompu."); //TODO: translate
            alert.initModality(Modality.APPLICATION_MODAL);
            alert.show();
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Gets the List of customers on this Map
     *
     * @return a list of Clients
     */
    public ArrayList<Customer> getCustomers() {
        return customers;
    }

    /**
     * Set the File used to save this Map
     *
     * @param file the File where this Map will be saved
     */
    public void setFile(File file) {
        this.file = file;
    }

    /**
     * Get the file used to save this Map
     *
     * @return the File used to save this Map
     */
    public File getFile() {
        return file;
    }
}
