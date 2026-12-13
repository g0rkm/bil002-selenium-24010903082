package tr.edu.sakarya.bil002.selenium.pages;

import java.math.BigDecimal;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

/** Saucedemo ürünler (envanter) sayfası: /inventory.html */
public class InventoryPage extends BasePage {

    private static final String PATH = "/inventory.html";

    private static final By TITLE = dataTest("title");
    private static final By INVENTORY_LIST = dataTest("inventory-list");
    private static final By SORT_SELECT = dataTest("product-sort-container");
    private static final By ACTIVE_SORT = dataTest("active-option");
    private static final By ITEM_NAMES = dataTest("inventory-item-name");
    private static final By ITEM_PRICES = dataTest("inventory-item-price");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    /** Giriş yapmadan sayfanın adresine doğrudan gider. */
    public void openDirectly() {
        driver.get(BASE_URL + "inventory.html");
    }

    /** URL'nin /inventory.html olmasını ve ürün listesinin görünmesini bekler. */
    public boolean isLoaded() {
        return waitForUrlContaining(PATH) && waitVisible(INVENTORY_LIST).isDisplayed();
    }

    public String getTitle() {
        return textOf(TITLE);
    }

    /** Sıralama listesinden görünen metniyle seçim yapar ve seçimin uygulanmasını bekler. */
    public void sortBy(String visibleText) {
        new Select(waitVisible(SORT_SELECT)).selectByVisibleText(visibleText);
        waitForText(ACTIVE_SORT, visibleText);
    }

    public List<String> getProductNames() {
        return textsOf(ITEM_NAMES);
    }

    /** Ürün fiyatları, ekrandaki sırayla ("$29.99" → 29.99). */
    public List<BigDecimal> getProductPrices() {
        return textsOf(ITEM_PRICES).stream()
                .map(price -> new BigDecimal(price.replace("$", "").trim()))
                .toList();
    }

    /** Ürünü sepete ekler; düğmenin "Remove" olmasını bekleyerek eklemenin işlendiğini doğrular. */
    public void addToCart(String productName) {
        click(productButton(productName));
        waitForText(productButton(productName), "Remove");
    }

    /** Ürünü bu sayfadan sepetten çıkarır; düğmenin "Add to cart" olmasını bekler. */
    public void removeFromCart(String productName) {
        click(productButton(productName));
        waitForText(productButton(productName), "Add to cart");
    }

    public String getCartButtonText(String productName) {
        return textOf(productButton(productName));
    }

    public void openProduct(String productName) {
        click(productName(productName));
    }
}
