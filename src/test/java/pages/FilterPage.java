package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class FilterPage extends BasePage {

    @FindBy(xpath = "//*[@id='amasty-shopby-product-list']/div[2]/ol/li")
    private List<WebElement> brandList;

    @FindBy(id = "amasty-shopby-product-list")
    private WebElement brandListContainer;

    public FilterPage(WebDriver driver) {
        super(driver);
    }

    // Deja trazabilidad rapida de las marcas visibles en la lista.
    public void logVisibleBrands() {
        waitUntilVisible(brandListContainer);
        for (WebElement brand : brandList) {
            System.out.println(brand.getText());
        }
    }

    public boolean isBrandListVisible() {
        return isElementVisible(brandListContainer);
    }
}
