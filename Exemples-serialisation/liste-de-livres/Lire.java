//Packages à importer afin d'utiliser l'objet File
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
// pour les listes 
import java.util.Iterator; // si besoin ... 
import java.util.LinkedList; // possible avec un ArrayList 

public class Lire {
	
  public static void main(String[] args) {
    // Identité du flux d'entrée 
    ObjectInputStream fichier_lecture;
    
    // objet persistant : liste des livres = ici c'est une liste chaînée  de livre  (LinkedList ou ArrayList) 
 	 LinkedList<Livre> objet = new LinkedList<Livre>();
 	 
 	
    try {
      //On récupère maintenant les données !

      fichier_lecture = new ObjectInputStream(
              new BufferedInputStream(
                new FileInputStream(
                  new File("le_livres.txt"))));
            
      try { // la lecture du fichier se fait directement dans un objet compatible avec l'écriture
		   // la taille est prise dans le fichier 
		   
		 
			objet=  ( LinkedList<Livre>)fichier_lecture.readObject();
      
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
      for(i=0; i< objet.size();i++)
       System.out.println(objet.get(i));

  }
}

