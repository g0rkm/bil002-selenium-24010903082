package tr.edu.sakarya.bil002.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Saucedemo giriş sayfası: https://www.saucedemo.com/ */
public class LoginPage extends BasePage {

    private static final By USERNAME = dataTest("username");
    private static final By PASSWORD = dataTest("password");
    private static final By LOGIN_BUTTON = dataTest("login-button");
    private static final By ERROR_MESSAGE = dataTest("error");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        driver.get(BASE_URL);
        waitVisible(USERNAME);
        return this;
    }

    public void loginAs(String username, String password) {
        type(USERNAME, username);
        type(PASSWORD, password);
        click(LOGIN_BUTTON);
    }

    /** Başarısız girişte formun üstünde beliren hata kutusunun metni. */
    public String getErrorMessage() {
        return textOf(ERROR_MESSAGE);
    }

    /** Giriş sayfasında mıyız: adres sitenin kök adresi ve giriş düğmesi görünür. */
    public boolean isOpen() {
        return waitVisible(LOGIN_BUTTON).isDisplayed() && BASE_URL.equals(driver.getCurrentUrl());
    }
}
