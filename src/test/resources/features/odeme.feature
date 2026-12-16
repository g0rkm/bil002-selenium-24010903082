# language: tr
# Adım tanımları: src/test/java/tr/edu/sakarya/bil002/selenium/stepdefs/OdemeSteps.java

Özellik: Ödeme
  Müşteri olarak sepetimdeki ürünler için teslimat bilgilerimi girip siparişimi tamamlayabilmek
  istiyorum; eksik bilgi girersem hangi alanın eksik olduğunu görmeliyim.

  Geçmiş:
    Diyelim ki standart kullanıcı olarak giriş yapmışım
    Ve sepette şu ürünler var:
      | Sauce Labs Backpack |
    Ve sepetten ödemeye geçmişim

  Senaryo taslağı: Eksik teslimat bilgisiyle ödemeye devam edilemez
    Eğer ki ad "<ad>", soyad "<soyad>" ve posta kodu "<posta_kodu>" girip devam edersem
    O zaman ödeme formunda "<hata_mesaji>" hatasını görmeliyim
    Ve ödeme bilgileri sayfasında kalmalıyım

    Örnekler:
      | eksik_alan | ad     | soyad | posta_kodu | hata_mesaji                    |
      | ad         |        | Mutlu | 54050      | Error: First Name is required  |
      | soyad      | Görkem |       | 54050      | Error: Last Name is required   |
      | posta kodu | Görkem | Mutlu |            | Error: Postal Code is required |

  Senaryo: Geçerli bilgilerle sipariş uçtan uca tamamlanır
    Eğer ki ad "Görkem", soyad "Mutlu" ve posta kodu "54050" girip devam edersem
    O zaman sipariş özetinde ara toplam "Item total: $29.99" olmalı
    Ve sipariş özetinde vergi "Tax: $2.40" olmalı
    Ve sipariş özetinde genel toplam "Total: $32.39" olmalı
    Eğer ki siparişi tamamlarsam
    O zaman "Thank you for your order!" onay mesajını görmeliyim
    Ve sepet rozeti görünmemeli

  Senaryo: Ödeme bilgileri adımından vazgeçilince sepete dönülür
    Eğer ki ödeme bilgileri adımında vazgeçersem
    O zaman sepet sayfası açılmalı
    Ve sepette yalnızca şu ürünler kalmalı:
      | Sauce Labs Backpack |
