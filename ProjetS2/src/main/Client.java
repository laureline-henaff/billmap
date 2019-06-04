package main;

import java.util.ArrayList;


public class Client {
    private static int numID = 0;
    private int numClient;
    private String nomClient;
    private String adresse;
    private String mail;
    private String telephone;
    private ArrayList<Billboard> billboards;

    public Client(String nom, String adr, String mal, String tel) {
        this.numID++;
        this.adresse = adr;
        this.mail = mal;
        this.nomClient = nom;
        this.telephone = tel;
        this.numClient = this.numID;
    }

    //--------------------------------Getters and Setters
    public int getNumClient() {
        return numClient;
    }

    public void setNumClient(int numClient) {
        this.numClient = numClient;
    }

    public String getNomClient() {
        return nomClient;
    }

    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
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
}
