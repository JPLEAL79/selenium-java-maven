package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class ConfigManager {

    private static final Logger LOGGER = Logger.getLogger(ConfigManager.class.getName());
    private static final String CONFIG_FILE = "config.properties";
    private static final String DEFAULT_CONFIG_FILE = "config.example.properties";

    private ConfigManager() {
    }

    public static Properties readPropertiesFile() {
        Properties properties = new Properties();

        try (InputStream inputStream = openConfigStream()) {
            if (inputStream == null) {
                LOGGER.warning("No configuration file was found in test resources.");
                return properties;
            }

            properties.load(inputStream);
        } catch (IOException exception) {
            LOGGER.log(Level.SEVERE, "Unable to load test configuration.", exception);
        }

        return properties;
    }

    private static InputStream openConfigStream() {
        InputStream configFile = ConfigManager.class.getClassLoader().getResourceAsStream(CONFIG_FILE);
        if (configFile != null) {
            return configFile;
        }

        LOGGER.warning("config.properties was not found. Falling back to config.example.properties.");
        return ConfigManager.class.getClassLoader().getResourceAsStream(DEFAULT_CONFIG_FILE);
    }
}
