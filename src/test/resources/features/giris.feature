# language: tr
# Adım tanımları: src/test/java/tr/edu/sakarya/bil002/selenium/stepdefs/GirisSteps.java

Özellik: Giriş ekranı
  Swag Labs kullanıcısı olarak sitenin verdiği demo hesaplarla giriş yapabilmek istiyorum,
  böylece ürünleri inceleyip alışveriş yapabilirim.
  Hatalı ya da eksik bilgiyle giriş denendiğinde neyin yanlış olduğunu bildiren bir mesaj görmeliyim.

  Geçmiş:
    Diyelim ki giriş sayfasındayım

  Senaryo: Standart kullanıcı geçerli bilgilerle giriş yapar
    Eğer ki "standard_user" kullanıcı adı ve "secret_sauce" şifresiyle giriş yaparsam
    O zaman ürünler sayfası açılmalı
    Ve ürünler sayfasının başlığı "Products" olmalı

  Senaryo taslağı: Hatalı veya eksik bilgiyle giriş reddedilir
    Eğer ki "<kullanici>" kullanıcı adı ve "<sifre>" şifresiyle giriş yaparsam
    O zaman "<hata_mesaji>" hata mesajını görmeliyim
    Ve giriş sayfasında kalmalıyım

    Örnekler:
      | durum                 | kullanici       | sifre        | hata_mesaji                                                               |
      | kilitlenmiş hesap     | locked_out_user | secret_sauce | Epic sadface: Sorry, this user has been locked out.                       |
      | yanlış şifre          | standard_user   | sauce_secret | Epic sadface: Username and password do not match any user in this service |
      | kayıtlı olmayan hesap | misafir_user    | secret_sauce | Epic sadface: Username and password do not match any user in this service |
      | şifre boş             | standard_user   |              | Epic sadface: Password is required                                        |
      | her iki alan boş      |                 |              | Epic sadface: Username is required                                        |

  Senaryo: Giriş yapmış kullanıcı oturumunu kapatır
    Eğer ki "standard_user" kullanıcı adı ve "secret_sauce" şifresiyle giriş yaparsam
    Ve menüden oturumu kapatırsam
    O zaman giriş sayfasına dönmeliyim

  Senaryo: Giriş yapmadan ürünler sayfasına erişilemez
    Eğer ki giriş yapmadan ürünler sayfasının adresine gidersem
    O zaman "Epic sadface: You can only access '/inventory.html' when you are logged in." hata mesajını görmeliyim
    Ve giriş sayfasında kalmalıyım
