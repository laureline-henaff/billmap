//Packages à importer afin d'utiliser l'objet File
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Ecrire {
  public static void main(String[] args) {
    //Nous déclarons nos objets en dehors du bloc try/catch
    ObjectOutputStream fichier_ecriture;  // pour l'écriture dans le fichier
    int taille = 3;
     Livre livres[]= new Livre[taille];  // un objet complexe : ici un tableau de 3 éléments 
     //Nous allons stocker chaque objet Livre dans le tableau livres 
      livres[0] = new Livre("Adams","Douglas", "Le Guide du Routard Galactique", 12.69);
 
      livres[1] = new Livre("Brussolo ","Serge", "Sécurité absolue", 15.45);
 
      livres[2] = new Livre("Card","Orson Scott", "Comment écrire de la Fantasy et de la Science-Fiction", 12.50);
  
      
// on sauvegarde l'objet livres (donc un tableau) dans le fichier  ...
    try {
      fichier_ecriture = new ObjectOutputStream(
              new BufferedOutputStream(
                new FileOutputStream(
                  new File("le_livres.txt")))); // le nom externe du fichier ... est "le_livres.txt" 
        	
	   fichier_ecriture.writeObject(taille ); // on sauvegarde la taille .... 
     
      fichier_ecriture.writeObject(livres ); // puis le tableau ....
   
      //Ne pas oublier de fermer le flux !
      fichier_ecriture.close();
     	
    } catch (FileNotFoundException e) { // cas d'exception  à l'ouverture 
      e.printStackTrace();
    } catch (IOException e) { // cas d'exception en écriture
      e.printStackTrace();
    }     	
  }
}

