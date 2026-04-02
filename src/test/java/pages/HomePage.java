package pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object de la pagina principal.
 * Centraliza las acciones de busqueda y las validaciones basicas del home.
 */
public class HomePage extends BasePage {

    @FindBy(xpath = "//*[@id='search']")
    private WebElement searchBox;

    @FindBy(xpath = "//*[@class='base']")
    private WebElement verifyProduct;

    /**
     * Inicializa los elementos mapeados con PageFactory.
     *
     * @param driver instancia activa del navegador
     */
    public HomePage(WebDriver driver) {
        super(driver);
    }

    /**
     * Busca un producto desde la caja de texto principal.
     *
     * @param productName nombre del producto a buscar
     */
    public void searchInTextBox(String productName) {
        typeInto(searchBox, productName);
        searchBox.sendKeys(Keys.ENTER);
    }

    /**
     * Valida que se muestre el titulo o encabezado del resultado encontrado.
     *
     * @return {@code true} si el producto o resultado es visible
     */
    public boolean verifyProduct() {
        return isElementVisible(verifyProduct);
    }
}



