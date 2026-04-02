package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import pages.FilterPage;
import pages.HomePage;
import pages.LoginPage;
import pages.ShoppingCartPage;
import utils.ConfigManager;

import java.time.Duration;
import java.util.Properties;

/**
 * Clase base para las pruebas de UI.
 * Se encarga de inicializar el navegador, cargar configuracion
 * y crear las paginas compartidas por los tests.
 */
public class BaseTest {

    private static final String BASE_URL = "https://www.casaroyal.cl/";
    private static final Duration IMPLICIT_WAIT = Duration.ofSeconds(30);
    private static final ThreadLocal<WebDriver> DRIVER_CONTAINER = new ThreadLocal<>();

    protected WebDriver driver;

    protected LoginPage loginPage;
    protected HomePage homePage;
    protected FilterPage filterPage;
    protected ShoppingCartPage shoppingCartPage;

    private Properties props;

    /**
     * Prepara el navegador y las paginas antes de cada prueba.
     *
     * @param browser nombre del navegador definido en TestNG
     */
    @BeforeMethod
    @Parameters("browser")
    public void setUp(String browser) {
        props = ConfigManager.readPropertiesFile();
        driver = initializeBrowser(browser);
        DRIVER_CONTAINER.set(driver);

        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        filterPage = new FilterPage(driver);
        shoppingCartPage = new ShoppingCartPage(driver);

        driver.get(BASE_URL);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(IMPLICIT_WAIT);
    }

    /**
     * Cierra el navegador al finalizar cada prueba.
     */
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        DRIVER_CONTAINER.remove();
    }

    /**
     * Obtiene una propiedad cargada desde el archivo de configuracion.
     *
     * @param propertyName nombre de la propiedad
     * @return valor configurado o cadena vacia si no existe
     */
    protected String getProperty(String propertyName) {
        return props.getProperty(propertyName, "");
    }

    /**
     * Expone el driver actual para utilidades transversales como listeners.
     *
     * @return driver asociado al hilo de ejecucion actual
     */
    public static WebDriver getDriver() {
        return DRIVER_CONTAINER.get();
    }

    /**
     * Resuelve el navegador solicitado y crea su driver correspondiente.
     *
     * @param browserName nombre del navegador solicitado
     * @return driver listo para ser utilizado en la prueba
     */
    private WebDriver initializeBrowser(String browserName) {
        BrowserType browser = BrowserType.fromString(browserName);

        return switch (browser) {
            case CHROME -> createChromeDriver();
            case FIREFOX -> createFirefoxDriver();
            case EDGE -> createEdgeDriver();
            case SAFARI -> new SafariDriver();
            default -> createChromeDriver();
        };
    }

    /**
     * Crea la instancia de Chrome con opciones base del framework.
     *
     * @return driver de Chrome configurado
     */
    private WebDriver createChromeDriver() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        options.addArguments("--start-maximized");
        options.addArguments("--disable-blink-features=AutomationControlled");
        return new ChromeDriver(options);
    }

    /**
     * Crea la instancia de Firefox con opciones base del framework.
     *
     * @return driver de Firefox configurado
     */
    private WebDriver createFirefoxDriver() {
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--disable-notifications");
        options.addArguments("--start-maximized");
        return new FirefoxDriver(options);
    }

    /**
     * Crea la instancia de Edge con opciones base del framework.
     *
     * @return driver de Edge configurado
     */
    private WebDriver createEdgeDriver() {
        EdgeOptions options = new EdgeOptions();
        options.addArguments("--disable-notifications");
        options.addArguments("--start-maximized");
        return new EdgeDriver(options);
    }
}





