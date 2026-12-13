package tr.edu.sakarya.bil002.selenium.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.tr.Diyelimki;
import io.cucumber.java.tr.Eğerki;
import io.cucumber.java.tr.Ozaman;
import io.cucumber.java.tr.Ve;
import tr.edu.sakarya.bil002.selenium.pages.InventoryPage;
import tr.edu.sakarya.bil002.selenium.pages.LoginPage;

/**
 * giris.feature adım tanımları. Locator içermez; yalnızca page nesnelerinin metotlarını çağırır.
 */
public class GirisSteps {

    @Diyelimki("giriş sayfasındayım")
    public void girisSayfasindayim() {
        new LoginPage(Hooks.getDriver()).open();
    }

    @Eğerki("{string} kullanıcı adı ve {string} şifresiyle giriş yaparsam")
    public void bilgileriyleGirisYaparsam(String kullaniciAdi, String sifre) {
        new LoginPage(Hooks.getDriver()).loginAs(kullaniciAdi, sifre);
    }

    @Ozaman("ürünler sayfası açılmalı")
    public void urunlerSayfasiAcilmali() {
        assertTrue(new InventoryPage(Hooks.getDriver()).isLoaded(),
                "Girişten sonra ürünler sayfası açılmadı.");
    }

    @Ve("ürünler sayfasının başlığı {string} olmalı")
    public void urunlerSayfasininBasligiOlmali(String beklenenBaslik) {
        assertEquals(beklenenBaslik, new InventoryPage(Hooks.getDriver()).getTitle());
    }
}
