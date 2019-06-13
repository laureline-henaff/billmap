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
    private Location loca; // Link between Location and BillBoard.
    private Date dateDebutLoca; // Used to show the start date of a billboard.
    private Date dateFinLoca; // Used to show the end date of a billboard.
    private boolean renouvellable; // Used to show if the 
    private Client client; // Link between Client and Billboard.
    private String nomClient; // Used to show the client's name of a billboard.
    private int trancheDureeLocation; // this instance variable is the minimum value of day you can rent a billboard. You can choose the number (a positive one) you want.
    private double posX; // posX and posY are used to place a billboard on a map.
    private double posY; //

    public Billboard(double tarif, String adresse, int tDL, double posx, double posy) {
        this.tarif = tarif;
        this.adresse = adresse;
        this.trancheDureeLocation = tDL;
        referencePanneauAuto = referencePanneauAuto + 1;
        this.referencePanneau = referencePanneauAuto;
        this.posX = posx;
        this.posY = posy;
        this.disponible = 1;
        this.client = null;
        this.nomClient = null;
        this.loca = null;
        this.dateDebutLoca = null;
        this.dateFinLoca = null;
    }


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


    public void loue(Client cli,int nbTrancheReserve,  String contenu, File img) {
    	
    	if (this.client != null) {
            System.out.println("Le panneau est déjà loué !"); // TODO: error message.
        } else if (cli == null) {
            System.out.println("Le client qui veut louer le panneau n'est pas valide !"); // TODO: error message.
        } else {
			
			Location loc;		
			loc = new Location(cli, this, nbTrancheReserve, this.tarif, contenu, img);
			System.out.println(" img + description locaiton effectuée");
			this.disponible = -1;
	        this.dateDebutLoca = loc.getDateDebut();
	        this.dateFinLoca = loc.getDateFin();
        }   	
    }
    
    
    public void loue(Client cli, int nbTrancheReserve, String contenu){
    	if (this.client != null) {
            System.out.println("Le panneau est déjà loué !"); // TODO: error message.
        } else if (cli == null) {
            System.out.println("Le client qui veut louer le panneau n'est pas valide !"); // TODO: error message.
        } else {
        	Location loc ;
			loc = new Location(cli, this, nbTrancheReserve, this.tarif, contenu);
			System.out.println(" description locaiton effectuée");
			this.disponible = -1;
			this.dateDebutLoca = loc.getDateDebut();
			this.dateFinLoca = loc.getDateFin();
			
        }
    }

    public void loue(Client cli, int nbTrancheReserve, File img){
    	if (this.client != null) {
            System.out.println("Le panneau est déjà loué !"); // TODO: error message.
        } else if (cli == null) {
            System.out.println("Le client qui veut louer le panneau n'est pas valide !"); // TODO: error message.
        } else {
        	Location loc ;
        	loc = new Location(cli, this, nbTrancheReserve, this.tarif, img);
    		System.out.println(" img locaiton effectuée");
    		this.disponible = -1;
            this.dateDebutLoca = loc.getDateDebut();
            this.dateFinLoca = loc.getDateFin();
            
        }

    }
    
    public String toString() {
        String aAffiche = "";
        if (this.disponible == 1) {
            aAffiche = "Billboard: " + this.getReferencePanneau() + " Disponible " + this.getTarif() + " " + this.getTrancheDureeLocation();
        } else if (this.disponible == 0) {
            aAffiche = "Billboard: " + this.getReferencePanneau() + " Renouvelable " + this.getTarif() + " " + this.getTrancheDureeLocation() + " " + this.getClient().getName() + " " + this.loca.getDateDebut() + " " + this.trancheDureeLocation + " " + this.loca.getDateFin();
        } else {
            aAffiche = "Billboard: " + this.getReferencePanneau() + " Indisponible " + this.getTarif() + " " + this.getTrancheDureeLocation() + " " + this.getClient().getName() + " " + this.loca.getDateDebut() + " " + this.trancheDureeLocation + " " + this.loca.getDateFin();
        }
        return aAffiche;
    }

    public void setClient(Client cli) {
        this.client = cli;
        this.nomClient = cli.getName();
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
