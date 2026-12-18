package tr.edu.sakarya.bil002.selenium.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tr.edu.sakarya.bil002.selenium.support.TestContext;

public class CheckoutSteps {

    private final TestContext context;

    public CheckoutSteps(TestContext context) {
        this.context = context;
    }

    @When("kullanıcı ödeme adımına geçer")
    public void odemeAdiminaGecer() {
        context.cartPage().checkout();
    }

    @When("ad {string} soyad {string} ve posta kodu {string} bilgilerini girer")
    public void bilgileriGirer(String ad, String soyad, String posta) {
        context.checkoutPage().fillInformation(ad, soyad, posta);
    }

    @When("devam eder")
    public void devamEder() {
        context.checkoutPage().continueToOverview();
    }

    @When("siparişi tamamlar")
    public void siparisiTamamlar() {
        context.checkoutPage().finish();
    }

    @Then("sipariş onay mesajı {string} görüntülenir")
    public void siparisOnayMesajiGoruntulenir(String beklenen) {
        assertEquals(beklenen, context.checkoutPage().completeMessage(),
                "Sipariş onay mesajı beklenen metin olmalı");
    }

    @Then("ödeme hata mesajı {string} içerir")
    public void odemeHataMesajiIcerir(String beklenen) {
        String mesaj = context.checkoutPage().errorMessage();
        assertTrue(mesaj.contains(beklenen),
                "Hata mesajı '" + beklenen + "' içermeli, gerçek mesaj: " + mesaj);
    }
}
