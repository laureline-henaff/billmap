//Package à importer
import java.io.Serializable;

public class Auteur implements Serializable{
  private String nom, prenom;
	
  public Auteur() {
  }
  public Auteur(String nom, String prenom ) {
    this.nom = nom;
    this.prenom = prenom;
  }
	
  public String toString(){
    return "\tNom : " + this.nom + " \tprenom : " + this.prenom + "\n";
  }	
}
