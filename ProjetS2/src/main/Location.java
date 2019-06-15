package main;

import java.io.File;
import java.io.Serializable;

/**
 * Class used to set the rent of the billboards
 *
 * @author Helary Valentin
 */
public class Location implements Serializable {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private final int JOUR_RESTANT = 5;

    private String descriptionContenu;
    private Date dateDebut;
    private Date dateFin;
    private double montantFacture;
    private boolean renouvelable;
    private int nbTrancheReserve; // il s'agit du nombre de trancheDureeLocation reserve
    private Client client;
    private Billboard panneau;
    private boolean accepteRenouveler = false;
    private String imagePath;

    public Location(Client client, Billboard panneau, int nbTrancheReserve, double tarif, String descriptionContenu) {
        this.client = client;
        this.panneau = panneau;
        this.nbTrancheReserve = nbTrancheReserve;
        this.descriptionContenu = descriptionContenu;
        this.dateDebut = new Date();
        this.montantFacture = calculerMontantFacture(this.nbTrancheReserve, tarif);
        this.dateFin = dateDebut.addDays(panneau.getTrancheDureeLocation() * nbTrancheReserve);

        if (accepteRenouveler) {
            renouvelerLocation();
        }

    }

    public Location(Client client, Billboard panneau, int nbTrancheReserve, double tarif, File image) {
        this(client, panneau, nbTrancheReserve, tarif, "");
        imagePath = image.getAbsolutePath();
    }
    
    public Location(Client client, Billboard panneau, int nbTrancheReserve, double tarif, String descriptionContenu, File image){
    	this(client, panneau, nbTrancheReserve, tarif, descriptionContenu);
    	imagePath = image.getAbsolutePath();
    }


    public Double calculerMontantFacture(int nbTrancheReserve, double tarif) {
        double facture = 0.0;

        facture = nbTrancheReserve * tarif;
        return facture;
    }

    public String toString() {
        return this.getClient().getName() + "début location : " + this.getDateDebut() + "nombre de tranche de temps réservé"
                + this.getNbTrancheReserve() + "montant de la location : " + this.calculerMontantFacture(nbTrancheReserve, this.panneau.getTarif()) + 
                "description du contenu du panneau : " + this.getDescriptionContenu() + "fin de la location";
    }

    public void afficherFacture() {
        System.out.println(this.toString());
    }

    public boolean panneauRenouvelable() {
        boolean renouvelable = false;
        if (dateDebut.remains(dateFin).getDays() <= JOUR_RESTANT) {
            renouvelable = true;
            panneau.setDisponible(0);
        }

        return renouvelable;
    }

    public void renouvelerLocation() {
        if (panneauRenouvelable() && accepteRenouveler) {
            if (new Date() == dateFin) {
                dateDebut = dateFin;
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

    public Client getClient() {
        return client;
    }


    public void setClient(Client client) {
        this.client = client;
    }


    public boolean isAccepteRenouveler() {
        return accepteRenouveler;
    }


    public void setAccepteRenouveler(boolean accepteRenouveler) {
        this.accepteRenouveler = accepteRenouveler;
    }

	public boolean isRenouvelable() {
		return renouvelable;
	}

	public void setRenouvelable(boolean renouvelable) {
		this.renouvelable = renouvelable;
	}

}
