package main;

import java.io.*;
import java.util.ArrayList;

public class Map implements Serializable {
    private ArrayList<Billboard> billboards;
    private File file;
    private String imagePath;

    public Map(String imagePath) {
        this.imagePath = imagePath;
        billboards = new ArrayList<>();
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
        } catch (IOException e) {
            System.out.println("Erreur de chargement de la carte"); //TODO: show alert
            return null;
        } catch (ClassNotFoundException e) {
            System.out.println("class not found");
            e.printStackTrace();
            return null;
        }
    }

    public void setFile(File file) {
        this.file = file;
    }

    public File getFile() {
        return file;
    }
}
