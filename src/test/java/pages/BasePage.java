package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Clase base para todos los Page Object del framework.
 * Centraliza la inicializacion de PageFactory y las esperas explicitas comunes.
 */
public abstract class BasePage {

    private static final Duration WAIT_DURATION = Duration.ofSeconds(15);

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    /**
     * Inicializa el driver, la espera explicita y los elementos de la pagina.
     *
     * @param driver instancia activa del navegador
     */
    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, WAIT_DURATION);
        PageFactory.initElements(driver, this);
    }

    /**
     * Espera que un elemento sea visible antes de devolverlo.
     *
     * @param element elemento a esperar
     * @return elemento visible
     */
    protected WebElement waitUntilVisible(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    /**
     * Espera que un elemento sea clickeable y realiza el click.
     *
     * @param element elemento objetivo
     */
    protected void clickOn(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    /**
     * Limpia e ingresa texto en un campo.
     *
     * @param element campo objetivo
     * @param value valor a ingresar
     */
    protected void typeInto(WebElement element, String value) {
        waitUntilVisible(element);
        element.clear();
        element.sendKeys(value);
    }

    /**
     * Valida si un elemento se encuentra visible.
     *
     * @param element elemento a validar
     * @return {@code true} si el elemento esta visible
     */
    protected boolean isElementVisible(WebElement element) {
        return waitUntilVisible(element).isDisplayed();
    }
}
