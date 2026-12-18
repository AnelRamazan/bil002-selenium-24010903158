package tr.edu.sakarya.bil002.selenium.pages;

import java.util.Locale;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/** Ürünler sayfası (giriş sonrası açılan envanter sayfası). */
public class ProductsPage extends BasePage {

    private final By pageTitle = By.cssSelector(".title");
    private final By cartBadge = By.cssSelector(".shopping_cart_badge");
    private final By cartLink = By.cssSelector(".shopping_cart_link");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public String title() {
        waitForUrlPart("inventory.html");
        return textOf(pageTitle);
    }

    public String currentUrl() {
        return driver.getCurrentUrl();
    }

    public void addToCart(String productName) {
        click(By.id("add-to-cart-" + slug(productName)));
    }

    public void removeFromCart(String productName) {
        click(By.id("remove-" + slug(productName)));
    }

    /** Sepet simgesindeki sayının beklenen değere gelmesini bekler; gelmezse false döner. */
    public boolean badgeShows(String expected) {
        try {
            return wait.until(ExpectedConditions.textToBe(cartBadge, expected));
        } catch (TimeoutException e) {
            return false;
        }
    }

    /** Sepet simgesindeki sayının kaybolmasını bekler; kaybolmazsa false döner. */
    public boolean badgeDisappears() {
        try {
            return wait.until(ExpectedConditions.invisibilityOfElementLocated(cartBadge));
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void openCart() {
        click(cartLink);
    }

    /** "Sauce Labs Backpack" -> "sauce-labs-backpack" (düğme kimliklerinde bu biçim kullanılır). */
    private static String slug(String productName) {
        return productName.toLowerCase(Locale.ROOT).replace(' ', '-');
    }
}
