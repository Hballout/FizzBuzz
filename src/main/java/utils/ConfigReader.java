package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties;
    static {
        try {
            properties = new Properties();
            FileInputStream input =
                    new FileInputStream(
                            "src/test/resources/config/config.properties");
            properties.load(input);
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public static String getEnvironment(){
        return  properties.getProperty("environment");
    }
    public static String getUrl() {
        String environment = getEnvironment();
        return properties.getProperty(
                environment + ".url" );
    }
    public static String getBrowser(){
        return properties.getProperty("browser");
    }
}