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

    @Override
    protected Object handleGetObject(String key) {
        if (key.equals("title")) return "billmap";
        if (key.equals("file")) return "Fichier";
        if (key.equals("edit")) return "Edition";
        if (key.equals("delete")) return "Supprimer";
        if (key.equals("save")) return "Enregistrer";
        if (key.equals("whatNameMap")) return "Quel nom voulez-vous donner à cette carte ?";
        if (key.equals("changeMap")) return "Changer de carte";
        if (key.equals("cancel")) return "Annuler";
        if (key.equals("addMap...")) return "Ajouter une carte…";
        if (key.equals("close")) return "Fermer";
        if (key.equals("newMap")) return "Nouvelle carte";
        if (key.equals("map")) return "Carte";
        if (key.equals("billboards")) return "Panneaux";
        if (key.equals("clients")) return "Clients";
        if (key.equals("shortcuts")) return "Raccourcis";
        if (key.equals("addClient")) return "Ajouter un client";
        if (key.equals("search")) return "Rechercher un panneau, une adresse, un client…";
        if (key.equals("newBillboard")) return "Nouveau panneau";
        if (key.equals("available")) return "Disponible";
        if (key.equals("soonAvailable")) return "Bientôt libre";
        if (key.equals("rented")) return "Loué";
        if (key.equals("rightClickHint")) return "Clic droit sur la carte pour ajouter un panneau";
        if (key.equals("noMap")) return "Aucune carte ouverte";
        if (key.equals("zoomIn")) return "Zoomer";
        if (key.equals("zoomOut")) return "Dézoomer";
        if (key.equals("addBillboardHere")) return "Ajouter un panneau ici";
        if (key.equals("deleteBillboard")) return "Supprimer le panneau";
        if (key.equals("billboardNo")) return "Panneau n°";
        if (key.equals("price")) return "Tarif";
        if (key.equals("minDuration")) return "Durée minimale";
        if (key.equals("days")) return "jours";
        if (key.equals("client")) return "Client";
        if (key.equals("content")) return "Contenu";
        if (key.equals("amount")) return "Montant";
        if (key.equals("noPhoto")) return "Aucune photo";
        if (key.equals("reserve")) return "Réserver ce panneau";
        if (key.equals("renew")) return "Renouveler la location";
        if (key.equals("modify")) return "Modifier";
        if (key.equals("cancelRental")) return "Annuler la location";
        if (key.equals("selectBillboard")) return "Sélectionnez un panneau sur la carte";
        if (key.equals("selectBillboardHint")) return "Cliquez sur une pastille pour voir sa fiche et gérer sa location.";
        if (key.equals("open")) return "Ouvrir";
        if (key.equals("changeMapHint")) return "Ouvrez une carte enregistrée, ou créez-en une à partir d'une image.";
        if (key.equals("period")) return "Période";
        if (key.equals("cancelRentalHeader")) return "Annuler la location du panneau n°";
        if (key.equals("cancelRentalText")) return "Le panneau redeviendra disponible. Cette action est définitive.";
        if (key.equals("keepRental")) return "Garder la location";
        return null;
    }

    @Override
    protected Set<String> handleKeySet() {
        return super.handleKeySet();
    }
}
