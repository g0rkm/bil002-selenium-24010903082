package tr.edu.sakarya.bil002.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Saucedemo ürün detay sayfası: /inventory-item.html?id=... */
public class ProductDetailPage extends BasePage {

    private static final String PATH = "/inventory-item.html";

    private static final By NAME = dataTest("inventory-item-name");
    private static final By PRICE = dataTest("inventory-item-price");
    private static final By BACK_TO_PRODUCTS = dataTest("back-to-products");

    public ProductDetailPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return waitForUrlContaining(PATH) && waitVisible(NAME).isDisplayed();
    }

    public String getName() {
        return textOf(NAME);
    }

    public String getPrice() {
        return textOf(PRICE);
    }

    public void backToProducts() {
        click(BACK_TO_PRODUCTS);
    }
}
