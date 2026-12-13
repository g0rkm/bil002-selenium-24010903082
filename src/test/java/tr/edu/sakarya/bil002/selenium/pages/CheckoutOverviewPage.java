package tr.edu.sakarya.bil002.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Ödeme 2. adım — sipariş özeti: /checkout-step-two.html */
public class CheckoutOverviewPage extends BasePage {

    private static final String PATH = "/checkout-step-two.html";

    private static final By SUBTOTAL = dataTest("subtotal-label");
    private static final By TAX = dataTest("tax-label");
    private static final By TOTAL = dataTest("total-label");
    private static final By FINISH = dataTest("finish");

    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return waitForUrlContaining(PATH) && waitVisible(FINISH).isDisplayed();
    }

    public String getSubtotal() {
        return textOf(SUBTOTAL);
    }

    public String getTax() {
        return textOf(TAX);
    }

    public String getTotal() {
        return textOf(TOTAL);
    }

    public void finish() {
        click(FINISH);
    }
}
