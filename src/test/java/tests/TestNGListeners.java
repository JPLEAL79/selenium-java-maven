package tests;

import io.qameta.allure.Allure;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.ScreenshotUtils;

import java.io.ByteArrayInputStream;
import java.nio.file.Path;
import java.util.logging.Logger;

/**
 * Listener centralizado para registrar eventos de TestNG
 * y capturar evidencias utiles durante la ejecucion.
 */
public class TestNGListeners implements ITestListener {

    private static final Logger LOGGER = Logger.getLogger(TestNGListeners.class.getName());

    @Override
    public void onTestStart(ITestResult result) {
        LOGGER.info("Inicio de prueba: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        LOGGER.info("Prueba exitosa: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        LOGGER.severe("Prueba fallida: " + result.getName());
        if (result.getThrowable() != null) {
            LOGGER.severe("Error detectado: " + result.getThrowable().getMessage());
        }

        byte[] screenshot = ScreenshotUtils.captureScreenshot(BaseTest.getDriver());
        if (screenshot.length > 0) {
            Allure.addAttachment(
                    "Captura - " + result.getName(),
                    new ByteArrayInputStream(screenshot)
            );
        }

        Path screenshotPath = ScreenshotUtils.saveScreenshot(BaseTest.getDriver(), result.getName());
        if (screenshotPath != null) {
            LOGGER.info("Captura almacenada en: " + screenshotPath);
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        LOGGER.warning("Prueba omitida: " + result.getName());
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
    }

    @Override
    public void onStart(ITestContext context) {
        LOGGER.info("Inicio de suite: " + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        LOGGER.info("Fin de suite: " + context.getName());
    }
}
