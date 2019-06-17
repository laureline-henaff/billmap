package main;

import java.io.File;
import java.io.Serializable;

/**
 * Class which allows billboard creation, update and to rent one of them.
 *
 * @author Louis Gaubert
 */

public class Billboard implements Serializable {

    private static int referencePanneauAuto = 0;

    private int disponible; //1: available | 0: almost available | -1: not available
    private double tarif;
    private String adresse;
    private int referencePanneau;
    private Rental loca; // Link between Rental and BillBoard.
    private Date dateDebutLoca; // Used to show the start date of a billboard.
    private Date dateFinLoca; // Used to show the end date of a billboard.
    private String nomClient; // Used to show the client's name of a billboard.
    private int trancheDureeLocation; // this instance variable is the minimum value of day you can rent a billboard. You can choose the number (a positive one) you want.
    private double posX; // posX and posY are used to place a billboard on a map.
    private double posY; //
    private String disponibleSt;

    /**
     * Constructor for a Billboard
     *
     * @param tarif   the price of the Billboard
     * @param adresse the address of the Billboard
     * @param tDL     the minimum amount of days you can rent a Billboard for per slices
     */
    public Billboard(double tarif, String adresse, int tDL) {
        this.tarif = tarif;
        this.adresse = adresse;
        this.trancheDureeLocation = tDL;
        referencePanneauAuto = referencePanneauAuto + 1;
        this.referencePanneau = referencePanneauAuto;
        setDisponible(1);
        this.nomClient = null;
        this.loca = null;
        this.dateDebutLoca = null;
        this.dateFinLoca = null;
    }

    /**
     * Constructor for a Billboard with its location
     *
     * @param tarif   the price of the Billboard
     * @param adresse the address of the Billboard
     * @param tDL     the minimum amount of days you can rent a Billboard for per slices
     * @param posx    the X position of the Billboard on the Map
     * @param posy    the Y position of the Billboard on the Map
     */
    public Billboard(double tarif, String adresse, int tDL, double posx, double posy) {
        this(tarif, adresse, tDL);
        this.posX = posx;
        this.posY = posy;
    }

    /**
     * Rent this Billboard with a textual description and an image
     *
     * @param cli              the Customer that rents this Billboard
     * @param nbTrancheReserve the number of slices rented
     * @param contenu          the textual description of the content
     * @param img              the visual description of the content
     */
    public void loue(Customer cli, int nbTrancheReserve, String contenu, File img) {
        loca = new Rental(cli, this, nbTrancheReserve, this.tarif, contenu, img);
        setDisponible(-1);
        this.dateDebutLoca = loca.getDateDebut();
        this.dateFinLoca = loca.getDateFin();
        nomClient = cli.getName();

        Main.getMainStage().getMapNode().placeBillboards();
    }

    /**
     * Rent this Billboard with a textual description
     *
     * @param cli              the Customer that rents this Billboard
     * @param nbTrancheReserve the number of slices rented
     * @param contenu          the textual description of the content
     */
    public void loue(Customer cli, int nbTrancheReserve, String contenu) {
        loca = new Rental(cli, this, nbTrancheReserve, this.tarif, contenu);
        setDisponible(-1);
        this.dateDebutLoca = loca.getDateDebut();
        this.dateFinLoca = loca.getDateFin();
        nomClient = cli.getName();

        Main.getMainStage().getMapNode().placeBillboards();
    }


    /**
     * Rent this Billboard with an image
     *
     * @param cli              the Customer that rents this Billboard
     * @param nbTrancheReserve the number of slices rented
     * @param img              the visual description of the content
     */
    public void loue(Customer cli, int nbTrancheReserve, File img) {
        loca = new Rental(cli, this, nbTrancheReserve, this.tarif, img);
        setDisponible(-1);
        this.dateDebutLoca = loca.getDateDebut();
        this.dateFinLoca = loca.getDateFin();
        nomClient = cli.getName();

        Main.getMainStage().getMapNode().placeBillboards();

    }

    /**
     * Clone this billboard with the same attributes, without increasing the number of Billboards
     *
     * @return the cloned Billboard
     */
    public Billboard clone() {
        Billboard b = new Billboard(getTarif(), getAdresse(), getTrancheDureeLocation(), getPosX(), getPosY());
        referencePanneauAuto--;
        referencePanneau = referencePanneauAuto;
        return b;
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


    public void setDisponible(int disponible) {
        this.disponible = disponible;
        switch (disponible) {
            case 1:
                disponibleSt = "disponible";
                break;
            case 0:
                disponibleSt = "en fin de location";
                break;
            case -1:
                disponibleSt = "indisponible";
                break;
        }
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

    public Rental getLoca() {
        return loca;
    }

    public Date getDateDebutLoca() {
        return dateDebutLoca;
    }

    public Date getDateFinLoca() {
        return dateFinLoca;
    }

    public String getNomClient() {
        return nomClient;
    }

    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
    }

    public String getDisponibleSt() {
        return disponibleSt;
    }
}
