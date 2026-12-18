package tr.edu.sakarya.bil002.selenium.support;

import org.openqa.selenium.WebDriver;
import tr.edu.sakarya.bil002.selenium.pages.CartPage;
import tr.edu.sakarya.bil002.selenium.pages.CheckoutPage;
import tr.edu.sakarya.bil002.selenium.pages.LoginPage;
import tr.edu.sakarya.bil002.selenium.pages.ProductsPage;

/**
 * Bir senaryo boyunca tarayıcıyı ve sayfa nesnelerini paylaşır.
 * PicoContainer her senaryo için yeni bir örnek üretir ve adım sınıflarına verir.
 */
public class TestContext {

    private WebDriver driver;
    private LoginPage loginPage;
    private ProductsPage productsPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    public WebDriver driver() {
        if (driver == null) {
            driver = DriverFactory.create();
        }
        return driver;
    }

    public boolean hasDriver() {
        return driver != null;
    }

    public LoginPage loginPage() {
        if (loginPage == null) {
            loginPage = new LoginPage(driver());
        }
        return loginPage;
    }

    public ProductsPage productsPage() {
        if (productsPage == null) {
            productsPage = new ProductsPage(driver());
        }
        return productsPage;
    }

    public CartPage cartPage() {
        if (cartPage == null) {
            cartPage = new CartPage(driver());
        }
        return cartPage;
    }

    public CheckoutPage checkoutPage() {
        if (checkoutPage == null) {
            checkoutPage = new CheckoutPage(driver());
        }
        return checkoutPage;
    }

    public void quit() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
