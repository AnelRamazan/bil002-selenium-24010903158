Feature: Sipariş verme
  Kullanıcı sepetindeki ürün için ödeme bilgilerini girerek siparişi tamamlar.

  Background:
    Given kullanıcı "standard_user" olarak giriş yapmıştır
    And "Sauce Labs Backpack" ürününü sepete ekler
    And kullanıcı sepet sayfasını açar
    And kullanıcı ödeme adımına geçer

  Scenario: Bilgiler eksiksiz girilince sipariş tamamlanır
    When ad "Ayse" soyad "Yilmaz" ve posta kodu "54000" bilgilerini girer
    And devam eder
    And siparişi tamamlar
    Then sipariş onay mesajı "Thank you for your order!" görüntülenir

  Scenario Outline: Eksik bilgiyle ödeme adımı reddedilir
    When ad "<ad>" soyad "<soyad>" ve posta kodu "<posta>" bilgilerini girer
    And devam eder
    Then ödeme hata mesajı "<hata>" içerir

    Examples:
      | ad   | soyad  | posta | hata                    |
      |      | Yilmaz | 54000 | First Name is required  |
      | Ayse |        | 54000 | Last Name is required   |
      | Ayse | Yilmaz |       | Postal Code is required |
