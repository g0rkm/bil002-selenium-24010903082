package tr.edu.sakarya.bil002.selenium.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.tr.Diyelimki;
import io.cucumber.java.tr.Eğerki;
import io.cucumber.java.tr.Ozaman;
import io.cucumber.java.tr.Ve;
import tr.edu.sakarya.bil002.selenium.pages.HeaderComponent;
import tr.edu.sakarya.bil002.selenium.pages.InventoryPage;
import tr.edu.sakarya.bil002.selenium.pages.LoginPage;

/**
 * giris.feature adım tanımları + diğer feature'ların ortak "giriş yapmışım" ön koşulu.
 * Locator içermez; yalnızca page nesnelerinin metotlarını çağırır.
 */
public class GirisSteps {

    private static final String STANDART_KULLANICI = "standard_user";
    private static final String DEMO_SIFRE = "secret_sauce";

    @Diyelimki("giriş sayfasındayım")
    public void girisSayfasindayim() {
        new LoginPage(Hooks.getDriver()).open();
    }

    @Diyelimki("standart kullanıcı olarak giriş yapmışım")
    public void standartKullaniciOlarakGirisYapmisim() {
        new LoginPage(Hooks.getDriver()).open().loginAs(STANDART_KULLANICI, DEMO_SIFRE);
        assertTrue(new InventoryPage(Hooks.getDriver()).isLoaded(),
                "Ön koşul sağlanamadı: standart kullanıcı ile giriş yapılamadı.");
    }

    @Eğerki("{string} kullanıcı adı ve {string} şifresiyle giriş yaparsam")
    public void bilgileriyleGirisYaparsam(String kullaniciAdi, String sifre) {
        new LoginPage(Hooks.getDriver()).loginAs(kullaniciAdi, sifre);
    }

    @Eğerki("giriş yapmadan ürünler sayfasının adresine gidersem")
    public void girisYapmadanUrunlerSayfasinaGidersem() {
        new InventoryPage(Hooks.getDriver()).openDirectly();
    }

    @Ve("menüden oturumu kapatırsam")
    public void menudenOturumuKapatirsam() {
        new HeaderComponent(Hooks.getDriver()).logout();
    }

    @Ozaman("ürünler sayfası açılmalı")
    public void urunlerSayfasiAcilmali() {
        assertTrue(new InventoryPage(Hooks.getDriver()).isLoaded(),
                "Ürünler sayfası açılmadı.");
    }

    @Ve("ürünler sayfasının başlığı {string} olmalı")
    public void urunlerSayfasininBasligiOlmali(String beklenenBaslik) {
        assertEquals(beklenenBaslik, new InventoryPage(Hooks.getDriver()).getTitle());
    }

    @Ozaman("{string} hata mesajını görmeliyim")
    public void hataMesajiniGormeliyim(String beklenenMesaj) {
        assertEquals(beklenenMesaj, new LoginPage(Hooks.getDriver()).getErrorMessage());
    }

    @Ve("giriş sayfasında kalmalıyım")
    public void girisSayfasindaKalmaliyim() {
        assertTrue(new LoginPage(Hooks.getDriver()).isOpen(),
                "Başarısız girişten sonra giriş sayfasından çıkıldı.");
    }

    @Ozaman("giriş sayfasına dönmeliyim")
    public void girisSayfasinaDonmeliyim() {
        assertTrue(new LoginPage(Hooks.getDriver()).isOpen(),
                "Oturum kapatıldıktan sonra giriş sayfasına dönülmedi.");
    }
}
