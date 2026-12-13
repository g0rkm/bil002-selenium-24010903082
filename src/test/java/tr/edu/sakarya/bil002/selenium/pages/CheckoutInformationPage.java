package tr.edu.sakarya.bil002.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Ödeme 1. adım — teslimat bilgileri formu: /checkout-step-one.html */
public class CheckoutInformationPage extends BasePage {

    private static final String PATH = "/checkout-step-one.html";

    private static final By FIRST_NAME = dataTest("firstName");
    private static final By LAST_NAME = dataTest("lastName");
    private static final By POSTAL_CODE = dataTest("postalCode");
    private static final By CONTINUE = dataTest("continue");
    private static final By CANCEL = dataTest("cancel");
    private static final By ERROR_MESSAGE = dataTest("error");

    public CheckoutInformationPage(WebDriver driver) {
        super(driver);
    }

    /** Formun açık olduğunu doğrular: adres 1. adım ve "Continue" düğmesi görünür. */
    public boolean isOpen() {
        return waitForUrlContaining(PATH) && waitVisible(CONTINUE).isDisplayed();
    }

    public void fillAndContinue(String firstName, String lastName, String postalCode) {
        type(FIRST_NAME, firstName);
        type(LAST_NAME, lastName);
        type(POSTAL_CODE, postalCode);
        click(CONTINUE);
    }

    public String getErrorMessage() {
        return textOf(ERROR_MESSAGE);
    }

    public void cancel() {
        click(CANCEL);
    }
}
