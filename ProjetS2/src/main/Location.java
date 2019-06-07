package main;

import java.io.Serializable;

public class Location implements Serializable {

    private String descriptionContenu;
    private Date dateDebut;
    private Date dateFin;
    private Double montantFacture;
    private boolean renouvellable;
    private int nbTrancheReserve; // il s'agit du nombre de trancheDureeLocation reserve
    private Client client;
    private Billboard panneau;

    public Location(Client cleint, Billboard panneau, int nbTrancheReserve, Double tarif, String descriptionContenu) {
        this.client = client;
        this.panneau = panneau;
        this.nbTrancheReserve = nbTrancheReserve;
        this.descriptionContenu = descriptionContenu;
        this.dateDebut = new Date();
        this.montantFacture = calculerMontantFacture(this.nbTrancheReserve, tarif);

    }


    public Double calculerMontantFacture(int nbTrancheReserve, double tarif) {
        Double facture = 0.0;

        facture = nbTrancheReserve * tarif;
        return facture;
    }


    public String getDescriptionContenu() {
        return descriptionContenu;
    }


    public void setDescriptionContenu(String descriptionContenu) {
        this.descriptionContenu = descriptionContenu;
    }


    public Date getDateDebut() {
        return dateDebut;
    }


    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }


    public Date getDateFin() {
        return dateFin;
    }


    public void setDateFin(Date dateFin) {
        this.dateFin = dateFin;
    }


    public Double getMontantFacture() {
        return montantFacture;
    }


    public void setMontantFacture(Double montantFacture) {
        this.montantFacture = montantFacture;
    }


    public int getNbTrancheReserve() {
        return nbTrancheReserve;
    }


    public void setNbTrancheReserve(int nbTrancheReserve) {
        this.nbTrancheReserve = nbTrancheReserve;
    }

    public void afficherFacture() {

    }


}
