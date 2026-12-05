//Packages à importer afin d'utiliser l'objet File
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Lire {
	
  public static void main(String[] args) {
    // Identité du flux d'entrée 
    ObjectInputStream fichier_lecture;
    
    // objet persistant : liste des livres = ici c'est un tableau de livre 
    int taille =0;
    Livre objet[]=new Livre[taille]; ;
    int cmpt=0; 
	
    try {
      //On récupère maintenant les données !

      fichier_lecture = new ObjectInputStream(
              new BufferedInputStream(
                new FileInputStream(
                  new File("le_livres.txt"))));
            
      try { // la lecture du fichier se fait directement dans un objet compatible avec l'écriture
		   // la taille est prise dans le fichier 
		   taille = (int)fichier_lecture.readObject();
		  // on reserve de la place pour l'objet
		   objet = new Livre[taille];
		   // et on lit le contenu du fichier 
			objet=  ( Livre[])fichier_lecture.readObject();
      
      } catch (ClassNotFoundException e) {
        e.printStackTrace();
      }
	 
      fichier_lecture.close();
        	
    } catch (FileNotFoundException e) {
				e.printStackTrace();
    } catch (IOException e) {
				e.printStackTrace();
    }
    
        System.out.println("Affichage des livres disponibles :");
        System.out.println("*************************\n");
     int i;
      for(i=0; i< objet.length;i++)
       System.out.println(objet[i]);

  }
}

