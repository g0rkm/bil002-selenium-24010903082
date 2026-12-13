package tr.edu.sakarya.bil002.selenium.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import io.cucumber.java.tr.Eğerki;
import io.cucumber.java.tr.Ozaman;
import io.cucumber.java.tr.Ve;
import java.util.Comparator;
import java.util.List;
import tr.edu.sakarya.bil002.selenium.pages.InventoryPage;
import tr.edu.sakarya.bil002.selenium.pages.ProductDetailPage;

/** urunler.feature adım tanımları: sıralama ve ürün detay sayfası. */
public class UrunSteps {

    @Eğerki("ürünleri {string} seçeneğine göre sıralarsam")
    public void urunleriSiralarsam(String siralama) {
        new InventoryPage(Hooks.getDriver()).sortBy(siralama);
    }

    /**
     * Listenin tamamının seçilen ölçüte göre sıralı olduğunu doğrular: ekrandaki sıra,
     * aynı listenin Java'da beklenen ölçüte göre sıralanmış hâliyle birebir aynı olmalı.
     */
    @Ozaman("ürün listesi {string} düzeninde olmalı")
    public void urunListesiDuzenindeOlmali(String siralama) {
        InventoryPage inventory = new InventoryPage(Hooks.getDriver());
        switch (siralama) {
            case "Name (A to Z)" -> sirali(inventory.getProductNames(), Comparator.naturalOrder());
            case "Name (Z to A)" -> sirali(inventory.getProductNames(), Comparator.reverseOrder());
            case "Price (low to high)" -> sirali(inventory.getProductPrices(), Comparator.naturalOrder());
            case "Price (high to low)" -> sirali(inventory.getProductPrices(), Comparator.reverseOrder());
            default -> fail("Bilinmeyen sıralama seçeneği: " + siralama);
        }
    }

    @Ve("listenin ilk ürünü {string} olmalı")
    public void listeninIlkUrunuOlmali(String beklenenUrun) {
        assertEquals(beklenenUrun, new InventoryPage(Hooks.getDriver()).getProductNames().get(0));
    }

    @Eğerki("{string} ürününün detayını açarsam")
    public void urununDetayiniAcarsam(String urun) {
        new InventoryPage(Hooks.getDriver()).openProduct(urun);
    }

    @Ozaman("ürün detay sayfasında {string} adı ve {string} fiyatı görünmeli")
    public void urunDetaySayfasindaAdVeFiyatGorunmeli(String beklenenAd, String beklenenFiyat) {
        ProductDetailPage detay = new ProductDetailPage(Hooks.getDriver());
        assertTrue(detay.isLoaded(), "Ürün detay sayfası açılmadı.");
        assertEquals(beklenenAd, detay.getName());
        assertEquals(beklenenFiyat, detay.getPrice());
    }

    @Ve("ürünlere geri dön düğmesine basarsam")
    public void urunlereGeriDonDugmesineBasarsam() {
        new ProductDetailPage(Hooks.getDriver()).backToProducts();
    }

    private static <T> void sirali(List<T> ekrandaki, Comparator<? super T> olcut) {
        List<T> beklenen = ekrandaki.stream().sorted(olcut).toList();
        assertEquals(beklenen, ekrandaki, "Ürün listesi beklenen düzende değil.");
    }
}
