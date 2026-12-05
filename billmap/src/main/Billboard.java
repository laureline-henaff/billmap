package main;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Class which allows billboard creation, update and to rent one of them.
 *
 * @author Louis Gaubert
 */

public class Billboard implements Serializable {
    //Same value as before the rental changes, so that the maps saved earlier can still be opened
    private static final long serialVersionUID = 7392349613553314190L;

    //A rental ending in this number of days or less makes the billboard "almost available"
    public static final int SOON_DAYS = 7;

    private static int referencePanneauAuto = 0;

    private int disponible; //1: available | 0: almost available | -1: not available
    private double tarif;
    private String adresse;
    private int referencePanneau;
    private Location loca; // Link between Location and BillBoard.
    private Client client; // Link between Client and Billboard.
    private int trancheDureeLocation; // this instance variable is the minimum value of day you can rent a billboard. You can choose the number (a positive one) you want.
    private double posX; // posX and posY are used to place a billboard on a map.
    private double posY; //

    public Billboard(double tarif, String adresse, int tDL) {
        this.tarif = tarif;
        this.adresse = adresse;
        this.trancheDureeLocation = tDL;
        referencePanneauAuto = referencePanneauAuto + 1;
        this.referencePanneau = referencePanneauAuto;
        this.disponible = 1;
        this.client = null;
        this.loca = null;
    }

    /**
     * End the rental if its last day is past
     */
    public void finLoue() {
        if (this.loca != null && this.loca.getDateFin() != null && this.loca.getDateFin().daysFromToday() <= 0) {
            annulerLocation();
            System.out.println("La location est terminée.");
        } else {
            System.out.println("La location n'est pas terminée");
        }
    }

    public void loue(int nbTrancheReserve, String contenu, Client cli) {
        loue(cli, nbTrancheReserve, LocalDate.now(), contenu);
    }

    /**
     * Rent this billboard
     *
     * @param cli              the client who rents the billboard
     * @param nbTrancheReserve the number of minimum durations rented
     * @param debut            the first day of the rental
     * @param contenu          what will be displayed on the billboard
     * @return true if the billboard has been rented
     */
    public boolean loue(Client cli, int nbTrancheReserve, LocalDate debut, String contenu) {
        if (this.client != null) {
            System.out.println("Le panneau est déjà loué !");
            return false;
        } else if (cli == null) {
            System.out.println("Le client qui veut louer le panneau n'est pas valide !");
            return false;
        }
        setLocation(cli, nbTrancheReserve, debut, contenu);
        return true;
    }

    /**
     * Change the client, the dates or the content of the current rental
     */
    public void modifierLocation(Client cli, int nbTrancheReserve, LocalDate debut, String contenu) {
        if (this.loca != null && cli != null)
            setLocation(cli, nbTrancheReserve, debut, contenu);
    }

    /**
     * Extend the current rental
     *
     * @param nbTranches the number of minimum durations to add
     */
    public void renouveler(int nbTranches) {
        if (this.loca != null && this.loca.getDateFin() != null) {
            this.loca.prolonger(nbTranches, this.tarif);
            updateDisponibilite();
        }
    }

    /**
     * Cancel the current rental: the billboard becomes available
     */
    public void annulerLocation() {
        this.client = null;
        this.loca = null;
        this.disponible = 1;
    }

    private void setLocation(Client cli, int nbTrancheReserve, LocalDate debut, String contenu) {
        this.loca = new Location(cli, this, nbTrancheReserve, this.tarif, contenu, debut);
        setClient(cli);
        updateDisponibilite();
    }

    /**
     * Update the availability from the dates of the rental. A finished rental is removed.
     */
    public void updateDisponibilite() {
        if (this.loca == null) {
            this.disponible = 1;
        } else if (this.loca.getDateFin() == null) {
            this.disponible = -1;
        } else {
            long daysLeft = this.loca.getDateFin().daysFromToday();
            if (daysLeft <= 0)
                annulerLocation();
            else if (daysLeft <= SOON_DAYS)
                this.disponible = 0;
            else
                this.disponible = -1;
        }
    }

    public String toString() {
        String aAffiche = "";
        if (this.disponible == 1) {
            aAffiche = "Billboard: " + this.getReferencePanneau() + " Disponible " + this.getTarif() + " " + this.getTrancheDureeLocation();
        } else if (this.disponible == 0) {
            aAffiche = "Billboard: " + this.getReferencePanneau() + " Renouvelable " + this.getTarif() + " " + this.getTrancheDureeLocation() + this.getClient() + " " + this.loca.getDateDebut() + " " + this.trancheDureeLocation + " " + this.loca.getDateFin();
        } else {
            aAffiche = "Billboard: " + this.getReferencePanneau() + " Indisponible " + this.getTarif() + " " + this.getTrancheDureeLocation() + this.getClient() + " " + this.loca.getDateDebut() + " " + this.trancheDureeLocation + " " + this.loca.getDateFin();
        }
        return aAffiche;
    }

    public void setClient(Client cli) {
        this.client = cli;
    }

    public static int getReferencePanneauAuto() {
        return referencePanneauAuto;
    }

    public static void setReferencePanneauAuto(int referencePanneauAuto) {
        Billboard.referencePanneauAuto = referencePanneauAuto;
    }

    public int getDisponible() {
        return disponible;
    }

    public double getTarif() {
        return tarif;
    }

    public double getPosX() {
        return posX;
    }

    public void setPosX(double posX) {
        this.posX = posX;
    }

    public double getPosY() {
        return posY;
    }

    public void setPosY(double posY) {
        this.posY = posY;
    }

    public void setTarif(double tarif) {
        this.tarif = tarif;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public int getReferencePanneau() {
        return referencePanneau;
    }

    public void setReferencePanneau(int referencePanneau) {
        this.referencePanneau = referencePanneau;
    }

    public int getTrancheDureeLocation() {
        return trancheDureeLocation;
    }

    public void setTrancheDureeLocation(int trancheDureeLocation) {
        this.trancheDureeLocation = trancheDureeLocation;
    }

    public Client getClient() {
        return client;
    }

    public Location getLoca() {
        return loca;
    }
}
