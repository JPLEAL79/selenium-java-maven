package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Utilidad para capturar evidencias de pantalla durante la ejecucion.
 */
public final class ScreenshotUtils {

    private static final Path SCREENSHOT_DIRECTORY = Paths.get("target", "screenshots");

    private ScreenshotUtils() {
    }

    /**
     * Captura la pantalla actual del navegador y la guarda en disco.
     *
     * @param driver instancia activa del navegador
     * @param testName nombre de la prueba
     * @return ruta del archivo generado o {@code null} si no fue posible capturarla
     */
    public static Path saveScreenshot(WebDriver driver, String testName) {
        if (!(driver instanceof TakesScreenshot screenshotDriver)) {
            return null;
        }

        try {
            Files.createDirectories(SCREENSHOT_DIRECTORY);
            String fileName = sanitizeFileName(testName) + ".png";
            Path screenshotPath = SCREENSHOT_DIRECTORY.resolve(fileName);
            Files.write(screenshotPath, screenshotDriver.getScreenshotAs(OutputType.BYTES));
            return screenshotPath;
        } catch (IOException exception) {
            return null;
        }
    }

    /**
     * Obtiene la captura de pantalla en bytes para adjuntarla a reportes.
     *
     * @param driver instancia activa del navegador
     * @return bytes de la imagen o arreglo vacio si no fue posible capturarla
     */
    public static byte[] captureScreenshot(WebDriver driver) {
        if (!(driver instanceof TakesScreenshot screenshotDriver)) {
            return new byte[0];
        }
        return screenshotDriver.getScreenshotAs(OutputType.BYTES);
    }

    private static String sanitizeFileName(String testName) {
        return testName.replaceAll("[^a-zA-Z0-9-_]", "_");
    }
}
