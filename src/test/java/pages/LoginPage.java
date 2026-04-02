package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object de autenticacion.
 * Contiene las acciones de inicio de sesion y sus validaciones asociadas.
 */
public class LoginPage extends BasePage {

    @FindBy(linkText = "Entrar")
    private WebElement enter;

    @FindBy(id = "email")
    private WebElement emailField;

    @FindBy(id = "pass")
    private WebElement passwordField;

    @FindBy(css = "fieldset .primary:nth-of-type(1) span")
    private WebElement loginButton;

    @FindBy(xpath = "//*[contains(text(),'Registrate')]")
    private WebElement verifyEmptyLogin;

    @FindBy(xpath = "//*[contains(text(),'Logout')]")
    private WebElement verifyLoginOk;

    /**
     * Inicializa la espera explicita y los elementos del formulario de login.
     *
     * @param driver instancia activa del navegador
     */
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Realiza el flujo de login con las credenciales recibidas.
     *
     * @param email correo del usuario
     * @param password contrasena del usuario
     */
    public void login(String email, String password) {
        clickOn(enter);
        typeInto(emailField, email);
        typeInto(passwordField, password);
        clickOn(loginButton);
    }

    /**
     * Valida el mensaje mostrado cuando el login es incompleto o invalido.
     *
     * @return {@code true} si el mensaje esperado esta visible
     */
    public boolean verifyEmptyLoginMessage() {
        return isElementVisible(verifyEmptyLogin);
    }

    /**
     * Verifica que el usuario haya iniciado sesion correctamente.
     *
     * @return {@code true} si se muestra la opcion de cierre de sesion
     */
    public boolean verifyLoginCorrect() {
        return isElementVisible(verifyLoginOk);
    }
}




