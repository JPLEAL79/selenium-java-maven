package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object del detalle del producto y carrito.
 * Reune las acciones necesarias para seleccionar cantidad y agregar al carrito.
 */
public class ShoppingCartPage extends BasePage {

    @FindBy(xpath = "//*[@id='amasty-shopby-product-list']/div[2]/ol/li[1]")
    private WebElement clickInProduct;

    @FindBy(xpath = "//*[@id='product-addtocart-button']")
    private WebElement verifyProduct;

    @FindBy(xpath = "//*[@id='qty']")
    private WebElement quantityField;

    @FindBy(xpath = "//*[@id='product-addtocart-button']")
    private WebElement addToCartButton;

    @FindBy(xpath = "//*[@class='message-success success message']")
    private WebElement verifyPurchase;

    /**
     * Inicializa la espera explicita y los elementos del flujo de compra.
     *
     * @param driver instancia activa del navegador
     */
    public ShoppingCartPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Abre el primer producto disponible desde el listado.
     */
    public void clickOnProduct() {
        clickOn(clickInProduct);
    }

    /**
     * Verifica que el detalle del producto este visible.
     *
     * @return {@code true} si el boton o seccion del producto esta visible
     */
    public boolean verifyExistingProduct() {
        return isElementVisible(verifyProduct);
    }

    /**
     * Actualiza la cantidad del producto a comprar.
     *
     * @param amount cantidad deseada
     */
    public void setProductQuantity(String amount) {
        typeInto(quantityField, amount);
    }

    /**
     * Envía la accion de agregar el producto al carrito.
     */
    public void submitAddToCart() {
        waitUntilVisible(addToCartButton);
        addToCartButton.submit();
    }

    /**
     * Valida el mensaje de compra o agregado exitoso al carrito.
     *
     * @return {@code true} si se muestra la confirmacion
     */
    public boolean verifyPurchaseSuccess() {
        return isElementVisible(verifyPurchase);
    }
}
