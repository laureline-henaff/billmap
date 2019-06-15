package main;


import java.io.File;
import java.io.Serializable;

/**
 * Class used to set the rent of the billboards
 *
 * @author Helary Valentin
 */
public class Rental implements Serializable {


    private final int JOUR_RESTANT = 5;

    private String descriptionContenu;
    private Date dateDebut;
    private Date dateFin;
    private double montantFacture;
    private boolean renouvellable;
    private int nbTrancheReserve; // il s'agit du nombre de trancheDureeLocation reserve
    private Customer customer;
    private Billboard panneau;
    private boolean accepteRenouveller = false;
    private String imagePath;

    public Rental(Customer customer, Billboard panneau, int nbTrancheReserve, double tarif, String descriptionContenu) {
        this.customer = customer;
        this.panneau = panneau;
        this.nbTrancheReserve = nbTrancheReserve;
        this.descriptionContenu = descriptionContenu;
        this.dateDebut = new Date();
        this.montantFacture = calculerMontantFacture(this.nbTrancheReserve, tarif);
        this.dateFin = dateDebut.addDays(panneau.getTrancheDureeLocation() * nbTrancheReserve);

        customer.increaseNBillboards();

        if (accepteRenouveller) {
            renouvellerLocation();
        }
    }

    public Rental(Customer customer, Billboard panneau, int nbTrancheReserve, double tarif, File image) {
        this(customer, panneau, nbTrancheReserve, tarif, "");
        imagePath = image.getAbsolutePath();
    }

    public Rental(Customer customer, Billboard panneau, int nbTrancheReserve, double tarif, String descriptionContenu, File image) {
        this(customer, panneau, nbTrancheReserve, tarif, descriptionContenu);
        imagePath = image.getAbsolutePath();
    }


    public Double calculerMontantFacture(int nbTrancheReserve, double tarif) {
        double facture;

        facture = nbTrancheReserve * tarif;
        return facture;
    }

    public String toString() {
        return this.getCustomer().getName() + " début location : " + this.getDateDebut() + "nombre de tranche de temps réservé "
                + this.getNbTrancheReserve() + " montant de la location : " + this.calculerMontantFacture(nbTrancheReserve, this.panneau.getTarif()) + " description du contenu du panneau : " + this.getDescriptionContenu() +
                " fin de la location";
    }

    public void afficherFacture() {
        System.out.println(this.toString());
    }

    public boolean panneauRenouvellable() {
        boolean renouvellable = false;
        if (Date.substract(dateDebut, dateFin).getDays() <= JOUR_RESTANT) {
            renouvellable = true;
            panneau.setDisponible(0);
        }

        return renouvellable;
    }

    public void renouvellerLocation() {
        if (panneauRenouvellable() && accepteRenouveller) {
            if (new Date().equals(dateFin)) {
                dateDebut = dateFin;
                renouvellable = false;
            }
        }
    }

    public String getDescriptionContenu() {
        return descriptionContenu;
    }


    public void setDescriptionContenu(String descriptionContenu) {
        this.descriptionContenu = descriptionContenu;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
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

    public Customer getCustomer() {
        return customer;
    }


    public void setCustomer(Customer customer) {
        this.customer = customer;
    }


    public boolean isAccepteRenouveller() {
        return accepteRenouveller;
    }


    public void setAccepteRenouveller(boolean accepteRenouveller) {
        this.accepteRenouveller = accepteRenouveller;
    }

    public Billboard getBillboard() {
        return panneau;
    }
}
