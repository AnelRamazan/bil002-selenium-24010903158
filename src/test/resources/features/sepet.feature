Feature: Alışveriş sepeti
  Giriş yapmış kullanıcı ürünleri sepete ekler ve sepetten çıkarır.

  Background:
    Given kullanıcı "standard_user" olarak giriş yapmıştır

  Scenario: Ürün sepete eklenir
    When "Sauce Labs Backpack" ürününü sepete ekler
    Then sepet simgesinde "1" yazar

  Scenario: İki ürün eklenince sepet sayacı 2 olur
    When "Sauce Labs Backpack" ürününü sepete ekler
    And "Sauce Labs Bike Light" ürününü sepete ekler
    Then sepet simgesinde "2" yazar

  Scenario: Sepete eklenen ürün sepetten çıkarılır
    When "Sauce Labs Backpack" ürününü sepete ekler
    And "Sauce Labs Backpack" ürününü sepetten çıkarır
    Then sepet simgesinde ürün sayısı görünmez

  Scenario: Sepet sayfasında eklenen ürün listelenir
    When "Sauce Labs Bike Light" ürününü sepete ekler
    And kullanıcı sepet sayfasını açar
    Then sepet listesinde "Sauce Labs Bike Light" ürünü görünür

  Scenario Outline: Farklı ürünler sepete eklenebilir
    When "<urun>" ürününü sepete ekler
    Then sepet simgesinde "1" yazar

    Examples:
      | urun                    |
      | Sauce Labs Backpack     |
      | Sauce Labs Bolt T-Shirt |
      | Sauce Labs Onesie       |
