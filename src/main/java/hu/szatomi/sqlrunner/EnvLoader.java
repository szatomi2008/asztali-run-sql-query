package hu.szatomi.sqlrunner;

import io.github.cdimascio.dotenv.Dotenv;

public class EnvLoader {
    private static final Dotenv DOTENV = Dotenv.configure()
            .ignoreIfMissing()
            .load();

    public static String get(String key, String defaultValue) {
        return DOTENV.get(key, defaultValue);
    }
}
