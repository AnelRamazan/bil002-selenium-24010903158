Feature: Kullanıcı girişi
  Kullanıcı SauceDemo uygulamasına geçerli ve geçersiz bilgilerle giriş yapmayı dener.

  Background:
    Given kullanıcı giriş sayfasını açar

  Scenario: Geçerli bilgilerle başarılı giriş
    When kullanıcı adı "standard_user" ve şifre "secret_sauce" ile giriş yapar
    Then ürünler sayfası görüntülenir

  Scenario: Yanlış şifre ile giriş reddedilir
    When kullanıcı adı "standard_user" ve şifre "yanlis_sifre" ile giriş yapar
    Then giriş hata mesajı "do not match any user" içerir

  Scenario: Kilitli kullanıcı giriş yapamaz
    When kullanıcı adı "locked_out_user" ve şifre "secret_sauce" ile giriş yapar
    Then giriş hata mesajı "locked out" içerir

  Scenario Outline: Eksik veya hatalı bilgilerle giriş reddedilir
    When kullanıcı adı "<kullanici>" ve şifre "<sifre>" ile giriş yapar
    Then giriş hata mesajı "<hata>" içerir

    Examples:
      | kullanici     | sifre        | hata                 |
      |               | secret_sauce | Username is required |
      | standard_user |              | Password is required |
      | yok_kullanici | yanlis       | do not match         |
