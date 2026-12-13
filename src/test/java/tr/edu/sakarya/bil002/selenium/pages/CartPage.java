package tr.edu.sakarya.bil002.selenium.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Saucedemo sepet sayfası: /cart.html */
public class CartPage extends BasePage {

    private static final String PATH = "/cart.html";

    private static final By TITLE = dataTest("title");
    private static final By ITEM_NAMES = dataTest("inventory-item-name");
    private static final By CHECKOUT = dataTest("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return waitForUrlContaining(PATH) && waitVisible(TITLE).isDisplayed();
    }

    /** Sepetteki ürün adları, eklenme sırasıyla. */
    public List<String> getItemNames() {
        isLoaded();
        return textsOf(ITEM_NAMES);
    }

    /** Ürünü sepetten çıkarır ve satırın sayfadan kalkmasını bekler. */
    public void remove(String productName) {
        click(productButton(productName));
        waitInvisible(productName(productName));
    }

    public void checkout() {
        click(CHECKOUT);
    }
}
