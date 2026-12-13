package tr.edu.sakarya.bil002.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Giriş sonrası tüm sayfalarda ortak olan üst bölüm: sepet simgesi + rozeti ve yan menü.
 * Birden çok sayfada tekrarlandığı için ayrı bir bileşen nesnesi olarak modellendi.
 */
public class HeaderComponent extends BasePage {

    private static final By CART_LINK = dataTest("shopping-cart-link");
    private static final By CART_BADGE = dataTest("shopping-cart-badge");
    private static final By MENU_BUTTON = By.id("react-burger-menu-btn");
    private static final By LOGOUT_LINK = dataTest("logout-sidebar-link");

    public HeaderComponent(WebDriver driver) {
        super(driver);
    }

    public String getCartBadgeText() {
        return textOf(CART_BADGE);
    }

    /** Sepet boşaldığında rozet DOM'dan kalkar; kaybolmasını bekler. */
    public boolean isCartBadgeGone() {
        return waitInvisible(CART_BADGE);
    }

    public void openCart() {
        click(CART_LINK);
    }

    /** Yan menüyü açar ve "Logout" bağlantısına tıklar (menü kayarak açıldığı için tıklanabilir olması beklenir). */
    public void logout() {
        click(MENU_BUTTON);
        click(LOGOUT_LINK);
    }
}
