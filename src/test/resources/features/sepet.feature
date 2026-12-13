# language: tr
# Adım tanımları: src/test/java/tr/edu/sakarya/bil002/selenium/stepdefs/SepetSteps.java

Özellik: Alışveriş sepeti
  Müşteri olarak ürünleri sepete ekleyip çıkarabilmek ve sepetimde ne olduğunu
  her an görebilmek istiyorum.

  Geçmiş:
    Diyelim ki standart kullanıcı olarak giriş yapmışım

  Senaryo: Sepete eklenen ürünler sepet sayfasında listelenir
    Eğer ki şu ürünleri sepete eklersem:
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |
    O zaman sepet simgesinde "2" görünmeli
    Ve sepete gittiğimde yalnızca şu ürünleri görmeliyim:
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |

  Senaryo: Sepet sayfasında bir ürün çıkarılır
    Diyelim ki sepette şu ürünler var:
      | Sauce Labs Backpack |
      | Sauce Labs Onesie   |
    Eğer ki sepet sayfasında "Sauce Labs Backpack" ürününü çıkarırsam
    O zaman sepette yalnızca şu ürünler kalmalı:
      | Sauce Labs Onesie |
    Ve sepet simgesinde "1" görünmeli

  Senaryo: Sepetteki tek ürün ürünler sayfasından çıkarılınca sepet boşalır
    Diyelim ki sepette şu ürünler var:
      | Sauce Labs Bolt T-Shirt |
    Eğer ki ürünler sayfasında "Sauce Labs Bolt T-Shirt" ürününü sepetten çıkarırsam
    O zaman sepet simgesi görünmemeli
    Ve "Sauce Labs Bolt T-Shirt" ürününün düğmesi "Add to cart" olmalı
