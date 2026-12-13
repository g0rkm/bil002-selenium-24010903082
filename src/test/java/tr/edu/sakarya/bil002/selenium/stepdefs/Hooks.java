package tr.edu.sakarya.bil002.selenium.stepdefs;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Her senaryodan önce temiz bir Chrome oturumu açar, senaryodan sonra kapatır.
 * Başarısız senaryoda ekran görüntüsü alır: Cucumber raporuna eklenir ve
 * target/screenshots/ altına kaydedilir.
 *
 * Headless mod: varsayılan açık; tarayıcıyı görmek için {@code mvn test -Dheadless=false}.
 */
public class Hooks {

    private static final Path SCREENSHOT_DIR = Path.of("target", "screenshots");

    private static WebDriver driver;

    @Before
    public void tarayiciyiBaslat() {
        driver = new ChromeDriver(chromeOptions());
    }

    @After
    public void tarayiciyiKapat(Scenario scenario) {
        if (driver == null) {
            return;
        }
        try {
            if (scenario.isFailed()) {
                ekranGoruntusuAl(scenario);
            }
        } finally {
            driver.quit();
            driver = null;
        }
    }

    /** Adım tanımlarının page nesnelerini oluştururken kullandığı aktif tarayıcı. */
    public static WebDriver getDriver() {
        if (driver == null) {
            throw new IllegalStateException("WebDriver başlatılmamış; @Before kancası çalışmadı.");
        }
        return driver;
    }

    private static ChromeOptions chromeOptions() {
        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(System.getProperty("headless", "true"))) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1366,900");

        // Chrome'un parola yöneticisi demo şifreyi "sızdırılmış" sayıp uyarı penceresi açabiliyor;
        // bu pencere görünür modda tıklamaları engellemesin diye kapatılıyor.
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);
        return options;
    }

    private static void ekranGoruntusuAl(Scenario scenario) {
        byte[] png = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        scenario.attach(png, "image/png", scenario.getName());
        try {
            Files.createDirectories(SCREENSHOT_DIR);
            String dosyaAdi = scenario.getName().replaceAll("[^A-Za-z0-9_-]+", "_") + ".png";
            Files.write(SCREENSHOT_DIR.resolve(dosyaAdi), png);
        } catch (IOException e) {
            scenario.log("Ekran görüntüsü diske yazılamadı: " + e.getMessage());
        }
    }
}
