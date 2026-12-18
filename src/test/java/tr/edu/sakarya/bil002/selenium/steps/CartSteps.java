package tr.edu.sakarya.bil002.selenium.steps;

import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.util.List;
import tr.edu.sakarya.bil002.selenium.support.TestContext;

public class CartSteps {

    private final TestContext context;

    public CartSteps(TestContext context) {
        this.context = context;
    }

    @When("{string} ürününü sepete ekler")
    public void urunuSepeteEkler(String urun) {
        context.productsPage().addToCart(urun);
    }

    @When("{string} ürününü sepetten çıkarır")
    public void urunuSepettenCikarir(String urun) {
        context.productsPage().removeFromCart(urun);
    }

    @When("kullanıcı sepet sayfasını açar")
    public void sepetSayfasiniAc() {
        context.productsPage().openCart();
    }

    @Then("sepet simgesinde {string} yazar")
    public void sepetSimgesindeYazar(String beklenen) {
        assertTrue(context.productsPage().badgeShows(beklenen),
                "Sepet simgesinde '" + beklenen + "' yazmalı");
    }

    @Then("sepet simgesinde ürün sayısı görünmez")
    public void sepetSimgesindeSayiGorunmez() {
        assertTrue(context.productsPage().badgeDisappears(),
                "Sepet boşken simgede sayı görünmemeli");
    }

    @Then("sepet listesinde {string} ürünü görünür")
    public void sepetListesindeUrunGorunur(String urun) {
        List<String> isimler = context.cartPage().itemNames();
        assertTrue(isimler.contains(urun),
                "Sepette '" + urun + "' olmalı, gerçek liste: " + isimler);
    }
}
