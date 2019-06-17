package main;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Class to manage clients
 *
 * @author Robin Jauzelon
 */
public class Customer implements Serializable {
    private static int numID = 0;
    private int id;
    private String name;
    private String adresse;
    private String mail;
    private String telephone;
    private ArrayList<Rental> rentals;
    private int nBillboards;

    /**
     * Constructor for a customer
     *
     * @param nom  the name of the customer
     * @param adr  the address of the customer
     * @param mail the mail address of the customer
     * @param tel  the phone number of the customer
     */
    public Customer(String nom, String adr, String mail, String tel) {
        numID++;
        this.adresse = adr;
        this.mail = mail;
        this.name = nom;
        this.telephone = tel;
        this.id = numID;
        nBillboards = 0;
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

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    //-------Other methods
    public double getBill() {
        int i = 0;
        double bill = 0;
        while (i <= rentals.size()) {
            bill = bill + rentals.get(i).calculerMontantFacture(rentals.get(i).getNbTrancheReserve(), rentals.get(i).getBillboard().getTarif());
            i++;
        }
        return bill;
    }

    public void increaseNBillboards() {
        nBillboards++;
    }

    public int getnBillboards() {
        return nBillboards;
    }

    public String toString() {
        return this.name;
    }
}
