package utils;

import io.github.cdimascio.dotenv.Dotenv;

public class EnvManager {

    private static final Dotenv dotenv = Dotenv.configure()
            .ignoreIfMissing()
            .load();

    public static String getBaseUrl(){
        return dotenv.get("BASE_URL");
    }

    public static boolean isHeadless(){
        return Boolean.parseBoolean(dotenv.get("HEADLESS","true"));
    }

    public static String getBrowser(){
        return dotenv.get("BROWSER","chromium");
    }

    public static int getTimeout(){
        return Integer.parseInt(dotenv.get("TIMEOUT","30000"));
    }
}
