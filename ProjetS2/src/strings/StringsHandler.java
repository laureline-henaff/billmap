package strings;

import java.util.Locale;
import java.util.ResourceBundle;

/**
 * Simple class to handle the language of the application
 *
 * @author Yanis Buis
 */
public class StringsHandler {

    /**
     * Get the Strings defined for the language of the computer
     *
     * @return the Strings adapted to the computer that uses the application
     */
    public static ResourceBundle getLocalStrings() {
        ResourceBundle strings;
        String language = Locale.getDefault().getLanguage();
        if (language.equals(new Locale("fr").getLanguage()))
            strings = new Strings_fr();
        else
            strings = new Strings();

        return strings;
    }
}
