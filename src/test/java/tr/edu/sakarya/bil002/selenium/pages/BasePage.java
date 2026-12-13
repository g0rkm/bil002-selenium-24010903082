package tr.edu.sakarya.bil002.selenium.pages;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Tüm page sınıflarının ortak tabanı. Öğelere erişim yalnızca açık bekleme
 * (WebDriverWait + ExpectedConditions) üzerinden yapılır; Thread.sleep kullanılmaz.
 */
public abstract class BasePage {

    protected static final String BASE_URL = "https://www.saucedemo.com/";

    private static final Duration TIMEOUT = Duration.ofSeconds(10);

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, TIMEOUT);
    }

    /** Saucedemo öğelerindeki data-test özelliğine göre locator üretir. */
    protected static By dataTest(String value) {
        return By.cssSelector("[data-test='" + value + "']");
    }

    /** Adı verilen ürünün ad öğesi (ürünler, sepet ve detay sayfalarında aynı data-test değeri). */
    protected static By productName(String name) {
        return By.xpath("//*[@data-test='inventory-item-name' and normalize-space()='" + name + "']");
    }

    /**
     * Adı verilen ürünün satırındaki düğme (Add to cart / Remove). Ürün adından yukarı çıkıp
     * düğme içeren en yakın kapsayıcıya geçer; böylece ürünler ve sepet sayfasında aynı mantık çalışır.
     */
    protected static By productButton(String name) {
        return By.xpath("//*[@data-test='inventory-item-name' and normalize-space()='" + name + "']"
                + "/ancestor::div[.//button][1]//button");
    }

    protected WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected boolean waitInvisible(By locator) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String text) {
        WebElement element = waitVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected String textOf(By locator) {
        return waitVisible(locator).getText();
    }

    /** Locator'a uyan tüm öğeler görünür olunca metinlerini sırasıyla döndürür. */
    protected List<String> textsOf(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator))
                .stream()
                .map(WebElement::getText)
                .toList();
    }

    protected void waitForText(By locator, String text) {
        wait.until(ExpectedConditions.textToBe(locator, text));
    }

    protected boolean waitForUrlContaining(String fragment) {
        return wait.until(ExpectedConditions.urlContains(fragment));
    }
}
