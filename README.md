# BIL 002 — Kısım 2: Selenium + Cucumber ile Web Otomasyonu

## Seçilen web uygulaması

[Swag Labs](https://www.saucedemo.com) sitesi, otomasyon testleri için tasarlanmış kararlı bir demo uygulamasıdır. Giriş için sitenin kendi demo hesapları kullanılır; ayrıca kayıt veya test verisi oluşturmak gerekmez. Arayüzdeki `data-test` öznitelikleri kararlı element seçicileri sağlar. Reklam ve açılır pencere bulunmadığından test akışları kesintiye uğramaz.

## Test edilen akışlar

Toplam **4 feature dosyasında 22 senaryo** bulunur. Üç özellikteki **Scenario Outline** örnekleri, farklı veri kümeleriyle aynı davranışı sınar.

- `giris.feature` — **8 senaryo**: geçerli bilgilerle giriş, hatalı veya eksik bilgilerle girişin reddedilmesi, oturumu kapatma ve giriş yapmadan ürünler sayfasına erişimin engellenmesi. Hatalı giriş senaryosu bir Scenario Outline ve beş örnek içerir.
- `urunler.feature` — **6 senaryo**: ürünleri dört farklı ölçüte göre sıralama, ürün adı ve fiyatını görüntüleme, ürün detayından listeye dönme. Sıralama senaryosu bir Scenario Outline ve dört örnek içerir.
- `sepet.feature` — **3 senaryo**: ürünleri sepete ekleme, sepetten çıkarma ve sepet göstergesinin doğru güncellenmesi.
- `odeme.feature` — **5 senaryo**: eksik teslimat bilgileriyle devam edilememesi, siparişin tamamlanması ve ödeme adımından sepete dönme. Eksik bilgi senaryosu bir Scenario Outline ve üç örnek içerir.

Son doğrulanmış çalıştırmada **22/22 senaryo geçti**.

## Kullanılan teknolojiler

- Java 17, Maven
- Selenium WebDriver 4.55.0 (Selenium Manager)
- Cucumber-JVM 7.18.1 (`cucumber-java`, `cucumber-junit-platform-engine`)
- JUnit 5.11.3 Platform Suite (koşucu)

## Gereksinimler

- JDK 17
- Maven 3.9 veya üzeri
- Google Chrome (sürücüyü Selenium Manager otomatik indirir)
- İnternet bağlantısı

## Proje yapısı

```
.
├── pom.xml
├── README.md
├── docs/
│   ├── RAPOR.md                       ← proje raporu
│   └── img/                           ← rapor görselleri / hata ekran görüntüleri
└── src/test/
    ├── java/tr/edu/sakarya/bil002/selenium/
    │   ├── pages/                     ← Page Object sınıfları (BasePage, LoginPage, InventoryPage, ProductDetailPage,
    │   │                                 HeaderComponent, CartPage, CheckoutInformationPage,
    │   │                                 CheckoutOverviewPage, CheckoutCompletePage)
    │   ├── stepdefs/                  ← Gherkin adım tanımları (Giris, Urun, Sepet, Odeme) + Hooks
    │   └── runner/                    ← CucumberTestRunner
    └── resources/features/            ← .feature dosyaları (giris, urunler, sepet, odeme)
```

## Çalıştırma

```bash
mvn test                    # headless (varsayılan)
mvn test -Dheadless=false   # tarayıcı görünür açılır
```

Tek bir senaryoyu adına göre çalıştırmak için:

```bash
mvn test "-Dcucumber.filter.name=Hatalı veya eksik bilgiyle giriş reddedilir"
```

## Raporlar ve ekran görüntüleri

Cucumber HTML raporu `target/cucumber-reports/cucumber.html` konumunda oluşturulur. Bir senaryo başarısız olduğunda ekran görüntüsü hem HTML rapora eklenir hem de `target/screenshots/<feature>-L<satır>-<senaryo adı>.png` biçiminde kaydedilir. Dosya adında Türkçe karakterler ASCII karşılıklarına çevrilir ve boşluklar alt çizgi olarak yazılır.
