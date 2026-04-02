package tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestNGListeners.class)
public class ShoppingCartTest extends BaseTest {

    @Test
    public void shouldAddProductToCartAfterSuccessfulLogin() {
        String productName = "radio";
        String quantity = "2";

        // El flujo valida autenticacion, busqueda y agregado al carrito.
        loginPage.login(getProperty("email"), getProperty("password"));
        Assert.assertTrue(loginPage.isLoginSuccessful(), "The user was not logged in successfully.");

        homePage.searchProduct(productName);
        Assert.assertTrue(homePage.isSearchResultVisible(), "Search results were not displayed.");

        filterPage.logVisibleBrands();
        Assert.assertTrue(filterPage.isBrandListVisible(), "The brand list was not displayed.");

        shoppingCartPage.openFirstProduct();
        Assert.assertTrue(shoppingCartPage.isProductDetailVisible(), "The product detail page was not displayed.");

        shoppingCartPage.updateProductQuantity(quantity);
        shoppingCartPage.addToCart();
        Assert.assertTrue(
                shoppingCartPage.isAddToCartConfirmationVisible(),
                "The product was not added to the shopping cart."
        );
    }
}
