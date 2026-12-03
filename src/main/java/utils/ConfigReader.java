package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties;

    // Load properties file
    public static void loadConfig() {

        properties = new Properties();

        try {
            FileInputStream fis = new FileInputStream(
                "src/main/resources/config.properties"
            );

            properties.load(fis);
            fis.close();

        } catch (IOException e) {
            throw new RuntimeException(
                "Unable to load config.properties file", e
            );
        }
    }

    // Read property value
    public static String getProperty(String key) {

        if (properties == null) {
            loadConfig();
        }

        return properties.getProperty(key);
    }
}
