package main;

public class Billboard {
	
	private static int referencePanneauAuto = 0;
	
    private int disponible; //1: available | 0: almost available | -1: not available
    private double tarif;
    private String adresse;
    private int referencePanneau;
    private Location loca; // Link between Location and BillBoard.
    private Client client; // Link between Client and Billboard.
    private int trancheDureeLocation; // this instance variable is the minimum value of day you can rent a billboard. You can choose the number (a positive one) you want.

    public Billboard(double tarif,String adresse, int tDL) {
        this.tarif = tarif;
        this.adresse = adresse;
        this.trancheDureeLocation = tDL;
        referencePanneauAuto = referencePanneauAuto + 1;
        this.referencePanneau = referencePanneauAuto;
        this.disponible = 1;
        this.client = null;
        this.loca = null;
    }
    
    public void setClient(Client cli){
    		this.client = cli;
    }
    
    public void finLoue(){
    	Date dateToday = new Date();
    	if(dateToday == this.loca.getDateFin()){
    		this.client = null;
    		this.loca = null;
    		this.disponible = 1;
    		System.out.println("La location est terminée.");
    	} else {
    		System.out.println("La location n'est pas terminée"); // TODO: error message.
    	}
    }
    
    public void loue(int nbTrancheReserve, String contenu, Client cli){
    	if(this.client != null){
    		System.out.println("Le panneau est déjà loué !"); // TODO: error message.
    	} else if(cli == null){
    		System.out.println("Le client qui veut louer le panneau n'est pas valide !"); // TODO: error message.
    	} else {
	    	Location loc = new Location(this.client, this, nbTrancheReserve, this.tarif, contenu);
	    	this.location = loc;
	    	setClient(cli);
	    	this.disponible = -1;
    	}
    }
    
    public String toString(){
    	String aAffiche = "";
    	if(this.disponible == 1){
    		aAffiche = "Billboard: " + this.getReferencePanneau() + " Disponible " + this.getTarif() + " " + this.getTrancheDureeLocation()
    	} else if(this.disponible == 0) {
    		aAffiche = "Billboard: " + this.getReferencePanneau() + " Renouvelable " + this.getTarif() + " " + this.getTrancheDureeLocation() + this.getClient() + " " + this.loca.getDateDebut() + " " +this.trancheDureeLocation.getDateFin();
    	} else {
    		aAffiche = "Billboard: " + this.getReferencePanneau() + " Indisponible " + this.getTarif() + " " + this.getTrancheDureeLocation() + this.getClient() + " " + this.loca.getDateDebut() + " " +this.trancheDureeLocation.getDateFin();
    	}
    	return aAffiche;
    }

    @Override
    public String toString() {
        return "Billboard with price : " + tarif;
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
	
	public Client getClient(){
		return client;
	}

}
