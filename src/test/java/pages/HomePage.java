package pages;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(id = "search")
    private WebElement searchBox;

    @FindBy(css = ".base")
    private WebElement searchResultTitle;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    // Ejecuta la busqueda principal del catalogo.
    public void searchProduct(String productName) {
        typeInto(searchBox, productName);
        searchBox.sendKeys(Keys.ENTER);
    }

    // Confirma que la pagina de resultados se haya renderizado.
    public boolean isSearchResultVisible() {
        return isElementVisible(searchResultTitle);
    }
}
