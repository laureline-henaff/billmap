package main;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Class to manage clients
 *
 * @author Robin Jauzelon
 */
public class Client implements Serializable {
    private static int numID = 0;
    private int id;
    private String name;
    private String adresse;
    private String mail;
    private String telephone;
    private ArrayList<Billboard> billboards;

    public Client(String nom, String adr, String mail, String tel) {
        numID++;
        this.adresse = adr;
        this.mail = mail;
        this.name = nom;
        this.telephone = tel;
        this.id = numID;
    }

    //--------------------------------Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getTelephone() {
        return telephone;
    }

    public ArrayList<Billboard> getBillboards() {
        return billboards;
    }

    public void setBillboards(ArrayList<Billboard> billboards) {
        this.billboards = billboards;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    //-------Other methods
    public double getBill() {
        int i = 0;
        double bill = 0;
        while (i <= billboards.size()) {
            bill = bill + billboards.get(i).getLoca().calculerMontantFacture(5, 5); //TODO: modify these sample values (5 and 5)
        }
        return bill;
    }
    
    public String toString(){
    	return this.name;
    }
}
