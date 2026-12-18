package tr.edu.sakarya.bil002.selenium.pages;

import java.util.List;
import java.util.stream.Collectors;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartPage extends BasePage {

    private final By itemName = By.cssSelector(".inventory_item_name");
    private final By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }


    public List<String> itemNames() {
        waitForUrlPart("cart.html");
        return wait.until(d -> {
            try {
                List<WebElement> elements = d.findElements(itemName);
                if (elements.isEmpty()) {
                    return null;
                }
                return elements.stream().map(WebElement::getText).collect(Collectors.toList());
            } catch (StaleElementReferenceException e) {
                return null;
            }
        });
    }

    public void checkout() {
        waitForUrlPart("cart.html");
        click(checkoutButton);
    }
}