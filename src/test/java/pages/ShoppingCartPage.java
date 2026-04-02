package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ShoppingCartPage extends BasePage {

    @FindBy(xpath = "//*[@id='amasty-shopby-product-list']/div[2]/ol/li[1]")
    private WebElement firstProductCard;

    @FindBy(id = "product-addtocart-button")
    private WebElement addToCartButton;

    @FindBy(id = "qty")
    private WebElement quantityField;

    @FindBy(css = ".message-success.success.message")
    private WebElement addToCartConfirmationMessage;

    public ShoppingCartPage(WebDriver driver) {
        super(driver);
    }

    // Abre el primer producto del resultado para continuar el flujo.
    public void openFirstProduct() {
        clickOn(firstProductCard);
    }

    public boolean isProductDetailVisible() {
        return isElementVisible(addToCartButton);
    }

    public void updateProductQuantity(String amount) {
        typeInto(quantityField, amount);
    }

    public void addToCart() {
        clickOn(addToCartButton);
    }

    // La confirmacion visual garantiza que la accion llego al carrito.
    public boolean isAddToCartConfirmationVisible() {
        return isElementVisible(addToCartConfirmationMessage);
    }
}
