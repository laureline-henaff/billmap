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
    private boolean renouvelable;
    private int nbTrancheReserve; // il s'agit du nombre de trancheDureeLocation reserve
    private Customer customer;
    private Billboard panneau;
    private boolean accepteRenouveler = false;
    private String imagePath;

    /**
     * Constructor for a Rental with a textual description of the content
     *
     * @param customer           the Customer that pays the rent
     * @param panneau            the Billboard that is rented
     * @param nbTrancheReserve   the number of slices reserved
     * @param tarif              the price of the Billboard
     * @param descriptionContenu the textual description of the content
     */
    public Rental(Customer customer, Billboard panneau, int nbTrancheReserve, double tarif, String descriptionContenu) {
        this.customer = customer;
        this.panneau = panneau;
        this.nbTrancheReserve = nbTrancheReserve;
        this.descriptionContenu = descriptionContenu;
        this.dateDebut = new Date();
        this.montantFacture = calculerMontantFacture(this.nbTrancheReserve, tarif);
        this.dateFin = dateDebut.addDays(panneau.getTrancheDureeLocation() * nbTrancheReserve);

        customer.increaseNBillboards();

        if (accepteRenouveler) {
            renouvellerLocation();
        }
    }

    /**
     * Constructor for a Rental with a visual description of the content
     *
     * @param customer         the Customer that pays the rent
     * @param panneau          the Billboard that is rented
     * @param nbTrancheReserve the number of slices reserved
     * @param tarif            the price of the Billboard
     * @param image            the visual description of the content
     */
    public Rental(Customer customer, Billboard panneau, int nbTrancheReserve, double tarif, File image) {
        this(customer, panneau, nbTrancheReserve, tarif, "");
        imagePath = image.getAbsolutePath();
    }

    /**
     * Constructor for a Rental with a textual and visual description of the content
     *
     * @param customer           the Customer that pays the rent
     * @param panneau            the Billboard that is rented
     * @param nbTrancheReserve   the number of slices reserved
     * @param tarif              the price of the Billboard
     * @param descriptionContenu the textual description of the content
     * @param image              the visual description of the content
     */
    public Rental(Customer customer, Billboard panneau, int nbTrancheReserve, double tarif, String descriptionContenu, File image) {
        this(customer, panneau, nbTrancheReserve, tarif, descriptionContenu);
        imagePath = image.getAbsolutePath();
    }


    /**
     * Calculate the amount of money that the Customer will pay
     *
     * @param nbTrancheReserve the number of slices reserved
     * @param tarif            the price of the Billboard
     * @return the amount that will be paid
     */
    public Double calculerMontantFacture(int nbTrancheReserve, double tarif) {
        double facture;

        facture = nbTrancheReserve * tarif;
        return facture;
    }

    public void afficherFacture() {
        System.out.println(this.toString());
    }

    /**
     * Checks if the Customer can renew the rent or not. It is possible if we are less than 5 days from the end of the rental
     *
     * @return true if the Customer can renew, false either way
     */
    public boolean panneauRenouvelable() {
        boolean renouvelable = false;
        if (Date.substract(dateDebut, dateFin).getDays() <= JOUR_RESTANT) {
            renouvelable = true;
            panneau.setDisponible(0);
        }

        return renouvelable;
    }

    /**
     * Renew this Rental
     */
    public void renouvellerLocation() {
        if (panneauRenouvelable() && accepteRenouveler) {
            if (new Date().equals(dateFin)) {
                dateDebut = dateFin;
                renouvelable = false;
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


    public boolean isAccepteRenouveler() {
        return accepteRenouveler;
    }


    public void setAccepteRenouveler(boolean accepteRenouveler) {
        this.accepteRenouveler = accepteRenouveler;
    }

    public Billboard getBillboard() {
        return panneau;
    }
}
