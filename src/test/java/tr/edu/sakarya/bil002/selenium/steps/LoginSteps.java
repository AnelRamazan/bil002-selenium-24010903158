package tr.edu.sakarya.bil002.selenium.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tr.edu.sakarya.bil002.selenium.support.TestContext;

public class LoginSteps {

    private final TestContext context;

    public LoginSteps(TestContext context) {
        this.context = context;
    }

    @Given("kullanıcı giriş sayfasını açar")
    public void girisSayfasiniAc() {
        context.loginPage().open();
    }

    @Given("kullanıcı {string} olarak giriş yapmıştır")
    public void kullaniciGirisYapmistir(String kullanici) {
        context.loginPage().open();
        context.loginPage().login(kullanici, "secret_sauce");
        assertEquals("Products", context.productsPage().title(),
                "Giriş sonrası ürünler sayfası açılmalı");
    }

    @When("kullanıcı adı {string} ve şifre {string} ile giriş yapar")
    public void girisYap(String kullanici, String sifre) {
        context.loginPage().login(kullanici, sifre);
    }

    @Then("ürünler sayfası görüntülenir")
    public void urunlerSayfasiGoruntulenir() {
        assertEquals("Products", context.productsPage().title(), "Sayfa başlığı Products olmalı");
        assertTrue(context.productsPage().currentUrl().contains("inventory.html"),
                "Adres inventory.html içermeli");
    }

    @Then("giriş hata mesajı {string} içerir")
    public void girisHataMesajiIcerir(String beklenen) {
        String mesaj = context.loginPage().errorMessage();
        assertTrue(mesaj.contains(beklenen),
                "Hata mesajı '" + beklenen + "' içermeli, gerçek mesaj: " + mesaj);
    }
}
