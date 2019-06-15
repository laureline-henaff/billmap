package strings;

import java.util.Set;

/**
 * Strings for the french version of the application
 *
 * @author Yanis Buis
 */
public class Strings_fr extends Strings {

    public Strings_fr() {

    }

    /**
     * Set all the strings that should be translated
     *
     * @param key the key of the String to get
     * @return the value bound to the key
     */
    @Override
    protected Object handleGetObject(String key) {
        //Basic
        if (key.equals("title")) return "Gestion de Panneaux Publicitaires";
        if (key.equals("file")) return "Fichier";
        if (key.equals("edit")) return "Edition";
        if (key.equals("delete")) return "Supprimer";
        if (key.equals("save")) return "Sauvegarder";
        if (key.equals("cancel")) return "Annuler";
        if (key.equals("close")) return "Fermer";
        if (key.equals("choose..")) return "Choisir...";
        if (key.equals("choose")) return "Choisir";
        if (key.equals("modify..")) return "Modifier...";
        if (key.equals("back")) return "Retour";

        //MainStage
        if (key.equals("")) return "";


        //Errors
        if (key.equals("error")) return "Erreur";
        if (key.equals("imgNotFound")) return "Image introuvable";
        if (key.equals("saveErr")) return "Une erreur est survenue pendant la sauvegarde.";

        //Map
        if (key.equals("deleteMap")) return "Supprimer la carte";
        if (key.equals("ignore")) return "Ignorer";
        if (key.equals("newMap")) return "Nouvelle carte";
        if (key.equals("addMap...")) return "Ajouter carte...";
        if (key.equals("whatNameMap")) return "Quel nom voulez-vous donner à cette carte ?";
        if (key.equals("changeMap")) return "Changer de carte";

        //Billboard
        if (key.equals("deleteBb?")) return "Voulez-vous vraiment supprimer ce panneau ?";
        if (key.equals("deleteBb")) return "Supprimer le panneau";
        if (key.equals("deleteBbTitle")) return "Suppression de panneau";
        if (key.equals("addBb..")) return "Ajouter un panneau...";
        if (key.equals("price")) return "Tarif";
        if (key.equals("location")) return "Localisation";
        if (key.equals("reference")) return "Référence";
        if (key.equals("reserve")) return "Réserver";
        if (key.equals("renewRent")) return "Renouveller la location";
        if (key.equals("cancelRent")) return "Annuler la location";
        if (key.equals("modifRent")) return "Modifier la location";

        //Customer
        if (key.equals("name")) return "Nom";
        if (key.equals("address")) return "Adresse";
        if (key.equals("mail")) return "Mail";
        if (key.equals("phone")) return "Téléphone";
        if (key.equals("newCust..")) return "Nouveau Customer...";
        if (key.equals("delCustomer?")) return "Voulez-vous vraiment supprimer ce client ?";
        return null;
    }

    @Override
    protected Set<String> handleKeySet() {
        return super.handleKeySet();
    }
}
