package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

/**
 * Page Object de la seccion de filtros.
 * Permite consultar y validar el listado de marcas mostrado en pantalla.
 */
public class FilterPage extends BasePage {

    @FindBy(xpath = "//*[@id='amasty-shopby-product-list']/div[2]/ol/li")
    private List<WebElement> brandList;

    @FindBy(xpath = "//*[@id='amasty-shopby-product-list']")
    private WebElement verifyBrandList;

    /**
     * Inicializa los elementos mapeados con PageFactory.
     *
     * @param driver instancia activa del navegador
     */
    public FilterPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Recorre e imprime las marcas visibles en la consola.
     */
    public void printBrandList() {
        waitUntilVisible(verifyBrandList);
        for (WebElement brand : brandList) {
            System.out.println(brand.getText());
        }
    }

    /**
     * Verifica que el contenedor del listado de marcas este visible.
     *
     * @return {@code true} si la lista de marcas se muestra en pantalla
     */
    public boolean verifyList() {
        return isElementVisible(verifyBrandList);
    }
}


