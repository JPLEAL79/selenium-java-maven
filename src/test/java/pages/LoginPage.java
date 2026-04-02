package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(linkText = "Entrar")
    private WebElement signInLink;

    @FindBy(id = "email")
    private WebElement emailField;

    @FindBy(id = "pass")
    private WebElement passwordField;

    @FindBy(css = "fieldset .primary:nth-of-type(1) span")
    private WebElement loginButton;

    @FindBy(xpath = "//*[contains(text(),'Registrate')]")
    private WebElement loginValidationMessage;

    @FindBy(xpath = "//*[contains(text(),'Logout')]")
    private WebElement logoutLink;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String email, String password) {
        clickOn(signInLink);
        typeInto(emailField, email);
        typeInto(passwordField, password);
        clickOn(loginButton);
    }

    public boolean isValidationMessageVisible() {
        return isElementVisible(loginValidationMessage);
    }

    // Usa el enlace de cierre de sesion como punto estable de validacion.
    public boolean isLoginSuccessful() {
        return isElementVisible(logoutLink);
    }
}
