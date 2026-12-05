//Package à importer
import java.io.Serializable;

// La classe des objets à sauvegarder doit implementer la classe Serializable !!!
public class Livre implements Serializable{
  private Auteur  nom_prenom; // un objet dans un autre ...
  private String  titre;
  private double prix;
	
  public Livre() {
  }
  public Livre(String nom, String prenom, String titre, double prix) {
    this.nom_prenom = new Auteur(nom,prenom);
    this.titre = titre;
    this.prix = prix;
  }
	
  public String toString(){
    return "Auteur " + this.nom_prenom + "\n Titre : " + this.titre + "\n Prix du livre : " + this.prix + "\n";
  }	
}
