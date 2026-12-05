//Packages à importer afin d'utiliser l'objet File
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

// pour les listes 
import java.util.Iterator;
import java.util.LinkedList;
public class Ecrire {
  public static void main(String[] args) {
    //Nous déclarons nos objets en dehors du bloc try/catch
    ObjectOutputStream fichier_ecriture;  // pour l'écriture dans le fichier
   
   	 LinkedList<Livre> livres = new LinkedList<Livre>();
   	 
   	 //Nous allons stocker chaque objet Livre dans le tableau livres 
      livres.add( new Livre("Adams","Douglas", "Le Guide du Routard Galactique", 12.69));
 
      livres.add(new Livre("Brussolo ","Serge", "Sécurité absolue", 15.45));
 
      livres.add(new Livre("Card","Orson Scott", "Comment écrire de la Fantasy et de la Science-Fiction", 12.50));
  
      
// on sauvegarde l'objet livres (donc un tableau) dans le fichier  ...
    try {
      fichier_ecriture = new ObjectOutputStream(
              new BufferedOutputStream(
                new FileOutputStream(
                  new File("le_livres.txt")))); // le nom externe du fichier ... est "le_livres.txt" 
        	
     
      fichier_ecriture.writeObject(livres ); // puis la liste ....
   
      //Ne pas oublier de fermer le flux !
      fichier_ecriture.close();
     	
    } catch (FileNotFoundException e) { // cas d'exception  à l'ouverture 
      e.printStackTrace();
    } catch (IOException e) { // cas d'exception en écriture
      e.printStackTrace();
    }     	
  }
}

