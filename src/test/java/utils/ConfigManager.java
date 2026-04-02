package utils;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Gestiona la carga centralizada de propiedades del framework.
 */
public class ConfigManager {

    private static final Logger LOGGER = Logger.getLogger(ConfigManager.class.getName());
    private static final String CLASSPATH_CONFIG_FILE = "config.properties";
    private static final Path LEGACY_CONFIG_PATH = Paths.get("src", "test", "java", "utils", "config.properties");

    private ConfigManager() {
    }

    /**
     * Carga las propiedades desde el classpath y mantiene compatibilidad
     * con la ubicacion historica del archivo si aun existe en el proyecto.
     *
     * @return propiedades del framework
     */
    public static Properties readPropertiesFile() {
        Properties props = new Properties();
        try (InputStream input = openConfigStream()) {
            if (input == null) {
                LOGGER.log(Level.WARNING, "No se encontro el archivo de configuracion.");
                return props;
            }
            props.load(input);
        } catch (IOException exception) {
            LOGGER.log(Level.SEVERE, "Error al cargar el archivo de configuracion: " + exception.getMessage(), exception);
        }
        return props;
    }

    private static InputStream openConfigStream() throws IOException {
        InputStream classpathResource = ConfigManager.class.getClassLoader()
                .getResourceAsStream(CLASSPATH_CONFIG_FILE);

        if (classpathResource != null) {
            LOGGER.info("Configuracion cargada desde classpath: " + CLASSPATH_CONFIG_FILE);
            return classpathResource;
        }

        if (Files.exists(LEGACY_CONFIG_PATH)) {
            LOGGER.warning("Se utilizara la ruta legacy de configuracion: " + LEGACY_CONFIG_PATH);
            return Files.newInputStream(LEGACY_CONFIG_PATH);
        }

        return null;
    }
}

