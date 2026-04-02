package tests;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

/**
 * Suite de pruebas funcionales del flujo principal de compra.
 */
@Listeners(TestNGListeners.class)
public class Tests extends BaseTest {

    /**
     * Valida que un usuario autenticado pueda buscar un producto
     * y avanzar en el flujo de agregado al carrito.
     */
    @Test
    public void testAddToCart() {
        String product = "radio";

        loginPage.login(getProperty("email"), getProperty("password"));
        Assert.assertTrue(loginPage.verifyLoginCorrect(), "El usuario no inicio sesion correctamente.");

        homePage.searchInTextBox(product);
        Assert.assertTrue(homePage.verifyProduct(), "No se visualizaron resultados para el producto buscado.");

        filterPage.printBrandList();
        Assert.assertTrue(filterPage.verifyList(), "La lista de marcas no se mostro correctamente.");

        shoppingCartPage.clickOnProduct();
        Assert.assertTrue(shoppingCartPage.verifyExistingProduct(), "El detalle del producto no se mostro correctamente.");

        shoppingCartPage.setProductQuantity("2");
        shoppingCartPage.submitAddToCart();
        Assert.assertTrue(shoppingCartPage.verifyPurchaseSuccess(), "El producto no fue agregado al carrito.");
    }
}

