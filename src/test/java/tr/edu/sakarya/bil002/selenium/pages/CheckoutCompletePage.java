package tr.edu.sakarya.bil002.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Ödeme 3. adım — sipariş onayı: /checkout-complete.html */
public class CheckoutCompletePage extends BasePage {

    private static final String PATH = "/checkout-complete.html";

    private static final By COMPLETE_HEADER = dataTest("complete-header");

    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return waitForUrlContaining(PATH) && waitVisible(COMPLETE_HEADER).isDisplayed();
    }

    public String getConfirmationHeader() {
        return textOf(COMPLETE_HEADER);
    }
}
