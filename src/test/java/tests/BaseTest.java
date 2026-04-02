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
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import pages.FilterPage;
import pages.HomePage;
import pages.LoginPage;
import pages.ShoppingCartPage;
import utils.ConfigManager;

import java.time.Duration;
import java.util.Properties;

public class BaseTest {

    private static final String BASE_URL = "https://www.casaroyal.cl/";
    private static final Duration IMPLICIT_WAIT = Duration.ofSeconds(30);
    private static final String[] COMMON_BROWSER_ARGUMENTS = {
            "--disable-notifications",
            "--start-maximized"
    };
    private static final ThreadLocal<WebDriver> DRIVER_CONTAINER = new ThreadLocal<>();

    protected WebDriver driver;
    protected LoginPage loginPage;
    protected HomePage homePage;
    protected FilterPage filterPage;
    protected ShoppingCartPage shoppingCartPage;

    private Properties props;

    @BeforeMethod
    @Parameters("browser")
    public void setUp(@Optional("chrome") String browser) {
        props = ConfigManager.readPropertiesFile();
        driver = initializeBrowser(browser);
        DRIVER_CONTAINER.set(driver);

        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        filterPage = new FilterPage(driver);
        shoppingCartPage = new ShoppingCartPage(driver);

        driver.manage().timeouts().implicitlyWait(IMPLICIT_WAIT);
        driver.manage().window().maximize();
        driver.get(BASE_URL);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        DRIVER_CONTAINER.remove();
    }

    protected String getProperty(String propertyName) {
        return props.getProperty(propertyName, "");
    }

    public static WebDriver getDriver() {
        return DRIVER_CONTAINER.get();
    }

    private WebDriver initializeBrowser(String browserName) {
        return switch (BrowserType.fromString(browserName)) {
            case CHROME -> createChromeDriver();
            case FIREFOX -> createFirefoxDriver();
            case EDGE -> createEdgeDriver();
            case SAFARI -> new SafariDriver();
        };
    }

    private WebDriver createChromeDriver() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments(COMMON_BROWSER_ARGUMENTS);
        options.addArguments("--disable-blink-features=AutomationControlled");
        return new ChromeDriver(options);
    }

    private WebDriver createFirefoxDriver() {
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments(COMMON_BROWSER_ARGUMENTS);
        return new FirefoxDriver(options);
    }

    private WebDriver createEdgeDriver() {
        EdgeOptions options = new EdgeOptions();
        options.addArguments(COMMON_BROWSER_ARGUMENTS);
        return new EdgeDriver(options);
    }
}
