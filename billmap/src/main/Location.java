package main;

import java.io.Serializable;
import java.time.LocalDate;

public class Location implements Serializable {
    //Same value as before the rental changes, so that the maps saved earlier can still be opened
    private static final long serialVersionUID = 2673465608159370789L;

    private String descriptionContenu;
    private Date dateDebut;
    private Date dateFin;
    private Double montantFacture;
    private boolean renouvellable;
    private int nbTrancheReserve; // il s'agit du nombre de trancheDureeLocation reserve
    private Client client;
    private Billboard panneau;

    public Location(Client client, Billboard panneau, int nbTrancheReserve, Double tarif, String descriptionContenu) {
        this(client, panneau, nbTrancheReserve, tarif, descriptionContenu, LocalDate.now());
    }

    /**
     * @param debut the first day of the rental. The rental lasts <code>nbTrancheReserve</code> times
     *              the minimum duration of the billboard.
     */
    public Location(Client client, Billboard panneau, int nbTrancheReserve, Double tarif, String descriptionContenu, LocalDate debut) {
        this.client = client;
        this.panneau = panneau;
        this.nbTrancheReserve = nbTrancheReserve;
        this.descriptionContenu = descriptionContenu;
        this.dateDebut = new Date(debut);
        this.dateFin = new Date(debut.plusDays((long) nbTrancheReserve * panneau.getTrancheDureeLocation()));
        this.montantFacture = calculerMontantFacture(this.nbTrancheReserve, tarif);
    }

    /**
     * Extend the rental
     *
     * @param nbTranches the number of durations to add
     * @param tarif      the price of one duration
     */
    public void prolonger(int nbTranches, double tarif) {
        nbTrancheReserve += nbTranches;
        dateFin = new Date(dateFin.getLocalDate().plusDays((long) nbTranches * panneau.getTrancheDureeLocation()));
        montantFacture = calculerMontantFacture(nbTrancheReserve, tarif);
    }

    public Client getClient() {
        return client;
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
