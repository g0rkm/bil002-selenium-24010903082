package tr.edu.sakarya.bil002.selenium.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.tr.Diyelimki;
import io.cucumber.java.tr.Eğerki;
import io.cucumber.java.tr.Ozaman;
import io.cucumber.java.tr.Ve;
import java.util.List;
import tr.edu.sakarya.bil002.selenium.pages.CartPage;
import tr.edu.sakarya.bil002.selenium.pages.HeaderComponent;
import tr.edu.sakarya.bil002.selenium.pages.InventoryPage;

/** sepet.feature adım tanımları; sepet ön koşulu ve sepet doğrulamaları odeme.feature'da da kullanılır. */
public class SepetSteps {

    @Diyelimki("sepette şu ürünler var:")
    public void sepetteSuUrunlerVar(List<String> urunler) {
        urunleriSepeteEkle(urunler);
    }

    @Eğerki("şu ürünleri sepete eklersem:")
    public void suUrunleriSepeteEklersem(List<String> urunler) {
        urunleriSepeteEkle(urunler);
    }

    @Eğerki("sepet sayfasında {string} ürününü çıkarırsam")
    public void sepetSayfasindaUrunuCikarirsam(String urun) {
        new HeaderComponent(Hooks.getDriver()).openCart();
        new CartPage(Hooks.getDriver()).remove(urun);
    }

    @Eğerki("ürünler sayfasında {string} ürününü sepetten çıkarırsam")
    public void urunlerSayfasindaUrunuSepettenCikarirsam(String urun) {
        new InventoryPage(Hooks.getDriver()).removeFromCart(urun);
    }

    @Ozaman("sepet rozetinde {string} görünmeli")
    public void sepetRozetindeGorunmeli(String beklenenSayi) {
        assertEquals(beklenenSayi, new HeaderComponent(Hooks.getDriver()).getCartBadgeText());
    }

    /** Sepet simgesi (bağlantı) sayfada kalır; boş sepette yalnızca ürün sayısı rozeti kaybolur. */
    @Ozaman("sepet rozeti görünmemeli")
    public void sepetRozetiGorunmemeli() {
        assertTrue(new HeaderComponent(Hooks.getDriver()).isCartBadgeGone(),
                "Sepet boş olmasına rağmen sepet rozetinde ürün sayısı görünüyor.");
    }

    @Ve("sepete gittiğimde yalnızca şu ürünleri görmeliyim:")
    public void sepeteGittigimdeYalnizcaSuUrunleriGormeliyim(List<String> beklenenUrunler) {
        new HeaderComponent(Hooks.getDriver()).openCart();
        assertEquals(beklenenUrunler, new CartPage(Hooks.getDriver()).getItemNames());
    }

    /** Sepet sayfasındayken (sayfa değiştirmeden) içeriği doğrular. */
    @Ozaman("sepette yalnızca şu ürünler kalmalı:")
    public void sepetteYalnizcaSuUrunlerKalmali(List<String> beklenenUrunler) {
        assertEquals(beklenenUrunler, new CartPage(Hooks.getDriver()).getItemNames());
    }

    @Ozaman("sepet sayfası açılmalı")
    public void sepetSayfasiAcilmali() {
        assertTrue(new CartPage(Hooks.getDriver()).isLoaded(), "Sepet sayfası açılmadı.");
    }

    @Ve("{string} ürününün düğmesi {string} olmalı")
    public void urununDugmesiOlmali(String urun, String beklenenMetin) {
        assertEquals(beklenenMetin, new InventoryPage(Hooks.getDriver()).getCartButtonText(urun));
    }

    private static void urunleriSepeteEkle(List<String> urunler) {
        InventoryPage inventory = new InventoryPage(Hooks.getDriver());
        urunler.forEach(inventory::addToCart);
    }
}
