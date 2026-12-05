package strings;

import java.util.Locale;
import java.util.ResourceBundle;

public class StringsHandler {

    public static ResourceBundle getLocalStrings() {
        ResourceBundle strings;
        String language = Locale.getDefault().getLanguage();
        if(language.equals(new Locale("fr").getLanguage()))
            strings = new Strings_fr();
        else
            strings = new Strings();

        return strings;
    }
}
