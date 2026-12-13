package tr.edu.sakarya.bil002.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Saucedemo ürünler (envanter) sayfası: /inventory.html */
public class InventoryPage extends BasePage {

    private static final String PATH = "/inventory.html";

    private static final By TITLE = dataTest("title");
    private static final By INVENTORY_LIST = dataTest("inventory-list");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    /** URL'nin /inventory.html olmasını ve ürün listesinin görünmesini bekler. */
    public boolean isLoaded() {
        return waitForUrlContaining(PATH) && waitVisible(INVENTORY_LIST).isDisplayed();
    }

    public String getTitle() {
        return textOf(TITLE);
    }
}
