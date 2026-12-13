# language: tr
# Adım tanımları: src/test/java/tr/edu/sakarya/bil002/selenium/stepdefs/UrunSteps.java

Özellik: Ürün listeleme
  Giriş yapmış bir müşteri olarak ürünleri farklı ölçütlere göre sıralayıp ayrıntılarını
  inceleyebilmek istiyorum, böylece aradığım ürünü kolayca bulabilirim.

  Geçmiş:
    Diyelim ki standart kullanıcı olarak giriş yapmışım

  Senaryo taslağı: Ürünler seçilen ölçüte göre sıralanır
    Eğer ki ürünleri "<siralama>" seçeneğine göre sıralarsam
    O zaman ürün listesi "<siralama>" düzeninde olmalı
    Ve listenin ilk ürünü "<ilk_urun>" olmalı

    Örnekler:
      | siralama            | ilk_urun                          |
      | Name (Z to A)       | Test.allTheThings() T-Shirt (Red) |
      | Price (low to high) | Sauce Labs Onesie                 |
      | Price (high to low) | Sauce Labs Fleece Jacket          |
      | Name (A to Z)       | Sauce Labs Backpack               |

  Senaryo: Ürün detay sayfasında doğru ad ve fiyat görünür
    Eğer ki "Sauce Labs Bike Light" ürününün detayını açarsam
    O zaman ürün detay sayfasında "Sauce Labs Bike Light" adı ve "$9.99" fiyatı görünmeli

  Senaryo: Ürün detayından ürün listesine dönülür
    Eğer ki "Sauce Labs Onesie" ürününün detayını açarsam
    Ve ürünlere geri dön düğmesine basarsam
    O zaman ürünler sayfası açılmalı
