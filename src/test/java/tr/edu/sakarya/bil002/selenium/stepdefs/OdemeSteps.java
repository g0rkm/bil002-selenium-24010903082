package tr.edu.sakarya.bil002.selenium.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.tr.Diyelimki;
import io.cucumber.java.tr.Eğerki;
import io.cucumber.java.tr.Ozaman;
import io.cucumber.java.tr.Ve;
import tr.edu.sakarya.bil002.selenium.pages.CartPage;
import tr.edu.sakarya.bil002.selenium.pages.CheckoutCompletePage;
import tr.edu.sakarya.bil002.selenium.pages.CheckoutInformationPage;
import tr.edu.sakarya.bil002.selenium.pages.CheckoutOverviewPage;
import tr.edu.sakarya.bil002.selenium.pages.HeaderComponent;

/** odeme.feature adım tanımları: teslimat formu, sipariş özeti ve onay. */
public class OdemeSteps {

    @Diyelimki("sepetten ödemeye geçmişim")
    public void sepettenOdemeyeGecmisim() {
        new HeaderComponent(Hooks.getDriver()).openCart();
        new CartPage(Hooks.getDriver()).checkout();
        assertTrue(new CheckoutInformationPage(Hooks.getDriver()).isOpen(),
                "Ön koşul sağlanamadı: ödeme bilgileri sayfası açılmadı.");
    }

    @Eğerki("ad {string}, soyad {string} ve posta kodu {string} girip devam edersem")
    public void bilgileriGiripDevamEdersem(String ad, String soyad, String postaKodu) {
        new CheckoutInformationPage(Hooks.getDriver()).fillAndContinue(ad, soyad, postaKodu);
    }

    @Eğerki("ödeme bilgileri adımında vazgeçersem")
    public void odemeBilgileriAdimindaVazgecersem() {
        new CheckoutInformationPage(Hooks.getDriver()).cancel();
    }

    @Ozaman("ödeme formunda {string} hatasını görmeliyim")
    public void odemeFormundaHatasiniGormeliyim(String beklenenMesaj) {
        assertEquals(beklenenMesaj, new CheckoutInformationPage(Hooks.getDriver()).getErrorMessage());
    }

    @Ve("ödeme bilgileri sayfasında kalmalıyım")
    public void odemeBilgileriSayfasindaKalmaliyim() {
        assertTrue(new CheckoutInformationPage(Hooks.getDriver()).isOpen(),
                "Eksik bilgiye rağmen ödeme bilgileri sayfasından çıkıldı.");
    }

    @Ozaman("sipariş özetinde ara toplam {string} olmalı")
    public void siparisOzetindeAraToplamOlmali(String beklenen) {
        CheckoutOverviewPage ozet = new CheckoutOverviewPage(Hooks.getDriver());
        assertTrue(ozet.isLoaded(), "Sipariş özeti sayfası açılmadı.");
        assertEquals(beklenen, ozet.getSubtotal());
    }

    @Ve("sipariş özetinde vergi {string} olmalı")
    public void siparisOzetindeVergiOlmali(String beklenen) {
        assertEquals(beklenen, new CheckoutOverviewPage(Hooks.getDriver()).getTax());
    }

    @Ve("sipariş özetinde genel toplam {string} olmalı")
    public void siparisOzetindeGenelToplamOlmali(String beklenen) {
        assertEquals(beklenen, new CheckoutOverviewPage(Hooks.getDriver()).getTotal());
    }

    @Eğerki("siparişi tamamlarsam")
    public void siparisiTamamlarsam() {
        new CheckoutOverviewPage(Hooks.getDriver()).finish();
    }

    @Ozaman("{string} onay mesajını görmeliyim")
    public void onayMesajiniGormeliyim(String beklenenMesaj) {
        CheckoutCompletePage onay = new CheckoutCompletePage(Hooks.getDriver());
        assertTrue(onay.isLoaded(), "Sipariş onay sayfası açılmadı.");
        assertEquals(beklenenMesaj, onay.getConfirmationHeader());
    }
}
