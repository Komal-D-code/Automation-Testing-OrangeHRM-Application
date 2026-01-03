package utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties prop = new Properties();

    static {
        try {
            InputStream input = ConfigReader.class
                    .getClassLoader()
                    .getResourceAsStream("Resourse/config.properties");

            if (input == null) {
                throw new RuntimeException("❌ config.properties not found in Resourse package");
            }

            prop.load(input);

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("❌ Failed to load config.properties");
        }
    }

    public static String getProperty(String key) {
        String value = prop.getProperty(key);
        if (value == null) {
            throw new RuntimeException("❌ Property '" + key + "' not found in config.properties");
        }
        return value;
    }
}
