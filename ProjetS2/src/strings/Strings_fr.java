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
        if (key.equals("saveAs")) return "Enregistrer sous...";
        if (key.equals("cancel")) return "Annuler";
        if (key.equals("close")) return "Fermer";
        if (key.equals("choose..")) return "Choisir...";
        if (key.equals("choose")) return "Choisir";
        if (key.equals("modify..")) return "Modifier...";
        if (key.equals("modify")) return "Modifier";
        if (key.equals("back")) return "Retour";
        if (key.equals("validate")) return "Valider";
        if (key.equals("chooseImg")) return "Choisir une image";

        //MainStage
        if (key.equals("custList")) return "Voir la liste des clients";
        if (key.equals("bbList")) return "Voir la liste des panneaux";
        if (key.equals("changeMap")) return "Changer de carte";


        //Errors
        if (key.equals("error")) return "Erreur";
        if (key.equals("imgNotFound")) return "Image introuvable";
        if (key.equals("imgNotExisting")) return "L'image de la carte n'existe plus !";
        if (key.equals("saveErr")) return "Une erreur est survenue pendant la sauvegarde.";
        if (key.equals("loadErr")) return "Erreur lors du chargement de la carte";
        if (key.equals("telErr")) return "Le numéro de téléphone devrait ressembler à : 0137689546";
        if (key.equals("mailErr")) return "L'adresse mail devrait ressembler à : john.doe@mail.com";
        if (key.equals("missDescrErr")) return "Vous devez proposer une description textuelle ou visuelle !";
        if (key.equals("descrErr")) return "La descrption doit comprendre entre 50 et 1000 caractères. Actuellement : ";
        if (key.equals("chooseCustErr")) return "Vous devez choisir un client !";

        //Map
        if (key.equals("deleteMap")) return "Supprimer la carte";
        if (key.equals("ignore")) return "Ignorer";
        if (key.equals("newMap")) return "Nouvelle carte";
        if (key.equals("addMap...")) return "Ajouter carte...";
        if (key.equals("whatNameMap")) return "Quel nom voulez-vous donner à cette carte ?";

        //Billboard
        if (key.equals("deleteBb?")) return "Voulez-vous vraiment supprimer ce panneau ?";
        if (key.equals("deleteBb")) return "Supprimer le panneau";
        if (key.equals("deleteBbTitle")) return "Suppression de panneau";
        if (key.equals("addBb..")) return "Ajouter un panneau...";
        if (key.equals("addBb")) return "Ajouter un panneau";
        if (key.equals("modifyBb")) return "Modifier le panneau...";
        if (key.equals("price")) return "Tarif";
        if (key.equals("location")) return "Localisation";
        if (key.equals("reference")) return "Référence";
        if (key.equals("duration")) return "Durée de location";
        if (key.equals("availability")) return "Disponibilité";
        if (key.equals("tenant")) return "Locataire";
        if (key.equals("contentDescr")) return "Description du contenu";
        if (key.equals("timeLeft")) return "Temps restant";
        if (key.equals("dates")) return "Dates";
        if (key.equals("days")) return "jours";
        if (key.equals("bill")) return "Facture";
        if (key.equals("reserve")) return "Réserver";
        if (key.equals("renewRent")) return "Renouveller la location";
        if (key.equals("cancelRent")) return "Annuler la location";
        if (key.equals("modifRent")) return "Modifier la location";
        if (key.equals("renewRent?")) return "Voulez-vous vraiment renouveler la location ?";
        if (key.equals("reserveDaySlices")) return "Nombre de jours à réserver (par tranche)";
        if (key.equals("nbDaySlices")) return "Nombre de tranches quotidiennes";
        if (key.equals("addDescr")) return "Ajouter la description du contenu du panneau";
        if (key.equals("addVisual")) return "Ajouter un visuel de votre publicité";
        if (key.equals("addRental")) return "Ajouter une location";
        if (key.equals("billboardList")) return "Liste des panneaux";
        if (key.equals("startDate")) return "Date de début";
        if (key.equals("endDate")) return "Date de fin";
        if (key.equals("billboards")) return "Panneaux";

        //Customer
        if (key.equals("name")) return "Nom";
        if (key.equals("address")) return "Adresse";
        if (key.equals("mail")) return "Mail";
        if (key.equals("phone")) return "Téléphone";
        if (key.equals("newCust..")) return "Nouveau client...";
        if (key.equals("delCustomer?")) return "Voulez-vous vraiment supprimer ce client ?";
        if (key.equals("addCust")) return "Ajouter un client";
        if (key.equals("manageCust")) return "Gérer les clients";
        if (key.equals("modifCust")) return "modifier un client";
        return null;
    }

    @Override
    protected Set<String> handleKeySet() {
        return super.handleKeySet();
    }
}
