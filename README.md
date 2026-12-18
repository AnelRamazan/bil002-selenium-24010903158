# BIL 002 – Selenium + Cucumber Arayüz Testleri (Bölüm 2)

Yazılım Doğrulama ve Sınama dersi dönem projesi, 2. bölüm.
Öğrenci no: 24010903158

Test edilen uygulama: <https://www.saucedemo.com/> (eğitim amaçlı demo e-ticaret sitesi).
Testler siteye yalnızca birkaç senaryo kadar hafif istek gönderir; yük testi yapılmaz.

## Gereksinimler

- JDK 17
- Maven 3.9+
- Google Chrome (varsayılan) veya Firefox
- Tarayıcı sürücüsünü (chromedriver/geckodriver) Selenium Manager kendisi indirir, elle kurulum gerekmez.

## Çalıştırma

```
mvn test
```

Varsayılan olarak Chrome **headless** (penceresiz) çalışır; bu sayede CI ortamında da aynı komut geçer.

| Amaç | Komut |
|---|---|
| Tarayıcıyı ekranda görmek | `mvn test -Dheadless=false` |
| Firefox ile çalıştırmak | `mvn test -Dbrowser=firefox` |

PowerShell'de noktalı parametreleri tırnak içine alın: `mvn test "-Dheadless=false"`.

Sonuç raporu: `target/cucumber-reports/cucumber.html` (hata olursa ekran görüntüsü rapora eklenir).

## Proje yapısı

```
src/test/
  resources/features/        giris.feature, sepet.feature, odeme.feature
  java/.../selenium/
    runner/RunCucumberTest   JUnit Platform Suite, tüm feature dosyalarını çalıştırır
    steps/                   LoginSteps, CartSteps, CheckoutSteps, Hooks (adım tanımları)
    pages/                   BasePage, LoginPage, ProductsPage, CartPage, CheckoutPage (Page Object Model)
    support/                 DriverFactory (tarayıcı), TestContext (senaryo boyunca paylaşılan durum)
```

## Senaryolar

| Feature | Senaryo | Tür |
|---|---|---|
| Kullanıcı girişi | Geçerli bilgilerle başarılı giriş | Pozitif |
| Kullanıcı girişi | Yanlış şifre ile giriş reddedilir | Negatif |
| Kullanıcı girişi | Kilitli kullanıcı giriş yapamaz | Negatif |
| Kullanıcı girişi | **Scenario Outline**: boş kullanıcı adı, boş şifre, geçersiz kullanıcı (3 örnek) | Negatif |
| Alışveriş sepeti | Ürün sepete eklenir | Pozitif |
| Alışveriş sepeti | İki ürün eklenince sayaç 2 olur | Pozitif |
| Alışveriş sepeti | Eklenen ürün sepetten çıkarılır | Pozitif |
| Alışveriş sepeti | Sepet sayfasında ürün listelenir | Pozitif |
| Alışveriş sepeti | **Scenario Outline**: üç farklı ürün sepete eklenir (3 örnek) | Pozitif |
| Sipariş verme | Bilgiler eksiksiz girilince sipariş tamamlanır | Pozitif |
| Sipariş verme | **Scenario Outline**: ad, soyad veya posta kodu eksik (3 örnek) | Negatif |

3 feature, 11 senaryo tanımı (3 Scenario Outline ile birlikte 17 çalışan senaryo).

## Tasarım kararları

- **Page Object Model:** Tüm lokatörler (`By`) yalnızca `pages` paketindeki sınıflardadır.
  Adım tanımları (`steps`) sadece sayfa sınıflarının metotlarını çağırır, ham lokatör içermez.
- **Açık beklemeler:** Tüm beklemeler `BasePage` içindeki `WebDriverWait` ile yapılır
  (görünürlük, tıklanabilirlik, adres, metin). `Thread.sleep` kullanılmaz; örtük (implicit) bekleme kapalıdır.
- **Anlamlı doğrulamalar:** Her senaryo bir `Then` adımında JUnit `assertEquals`/`assertTrue` ile
  beklenen sonucu (başlık, hata metni, sepet sayacı, onay mesajı) kontrol eder.
- **Bağımsız senaryolar:** Her senaryo kendi tarayıcısını açar ve kapatır (`Hooks`).

## CI

`.github/workflows/ci.yml` her push'ta `mvn -B test` komutunu Ubuntu üzerinde headless Chrome ile çalıştırır
ve Cucumber raporunu artifact olarak saklar.
