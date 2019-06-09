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
        if (key.equals("title")) return "Gestion de Panneaux Publicitaires";
        if (key.equals("file")) return "Fichier";
        if (key.equals("edit")) return "Edition";
        if (key.equals("delete")) return "Supprimer";
        if (key.equals("save")) return "Sauvegarder";
        if (key.equals("whatNameMap")) return "Quel nom voulez-vous donner à cette carte ?";
        if (key.equals("changeMap")) return "Changer de carte";
        if (key.equals("cancel")) return "Annuler";
        if (key.equals("addMap...")) return "Ajouter carte...";
        if (key.equals("close")) return "Fermer";
        if (key.equals("newMap")) return "Nouvelle carte";
        return null;
    }

    @Override
    protected Set<String> handleKeySet() {
        return super.handleKeySet();
    }
}
