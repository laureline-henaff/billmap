package main;

import javafx.scene.control.Alert;

import java.io.*;
import java.util.ArrayList;

public class Map implements Serializable {
    private ArrayList<Billboard> billboards;
    private File file;
    private String imagePath;
    private ArrayList<Client> clients;

    public Map(String imagePath) {
        this.imagePath = imagePath;
        billboards = new ArrayList<>();
        clients = new ArrayList<>();
    }

    public String getImagePath() {
        return imagePath;
    }

    public ArrayList<Billboard> getBillboards() {
        return billboards;
    }

    public static Map fromFile(File file) {
        try {
            FileInputStream fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis);
            Map map = (Map) ois.readObject();
            ois.close();
            return map;
        } catch (IOException e) { //TODO: WARNING: app crashes when these errors occurs because we return null
            Alert alert = new Alert(Alert.AlertType.ERROR, "Erreur lors du chargement de la carte"); //TODO: translate
            alert.show();
            return null;
        } catch (ClassNotFoundException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Erreur lors du chargement de la carte. Votre fichier pourrait être corrompu."); //TODO: translate
            alert.show();
            e.printStackTrace();
            return null;
        }
    }

    public ArrayList<Client> getClients() {
        return clients;
    }

    public void setFile(File file) {
        this.file = file;
    }

    public File getFile() {
        return file;
    }
}
