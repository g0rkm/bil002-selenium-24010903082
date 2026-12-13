# BIL 002 — Kısım 2: Selenium + Cucumber ile Web Otomasyonu

> Bu README iskelet hâlindedir; site seçimi ve senaryolar netleştikçe doldurulacaktır.

## Seçilen web uygulaması

_TODO: Site adresi ve neden seçildiği._

## Test edilen akışlar

_TODO: En az 2 farklı sayfa/işlev._

## Kullanılan teknolojiler

- Java 17, Maven
- Selenium WebDriver 4 (Selenium Manager)
- Cucumber-JVM 7 (`cucumber-java`, `cucumber-junit-platform-engine`)
- JUnit 5 Platform Suite (koşucu)

## Proje yapısı

```
.
├── pom.xml
├── README.md
├── docs/img/                         ← rapor görselleri / hata ekran görüntüleri
└── src/test/
    ├── java/tr/edu/sakarya/bil002/selenium/
    │   ├── pages/                    ← Page Object sınıfları (BasePage, LoginPage, InventoryPage, ProductDetailPage,
    │   │                                HeaderComponent, CartPage, CheckoutInformationPage,
    │   │                                CheckoutOverviewPage, CheckoutCompletePage)
    │   ├── stepdefs/                 ← Gherkin adım tanımları (Giris, Urun, Sepet, Odeme) + Hooks
    │   └── runner/                   ← CucumberTestRunner
    └── resources/features/           ← .feature dosyaları (giris, urunler, sepet, odeme)
```

## Çalıştırma

```bash
mvn test                    # headless (varsayılan)
mvn test -Dheadless=false   # tarayıcı görünür açılır
```
