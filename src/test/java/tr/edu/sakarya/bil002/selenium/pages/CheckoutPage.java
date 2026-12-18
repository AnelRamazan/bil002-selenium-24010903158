package tr.edu.sakarya.bil002.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Ödeme adımları: bilgi girişi, özet ve sipariş tamamlama sayfaları. */
public class CheckoutPage extends BasePage {

    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By postalCodeField = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By finishButton = By.id("finish");
    private final By errorBox = By.cssSelector("[data-test='error']");
    private final By completeHeader = By.cssSelector(".complete-header");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void fillInformation(String firstName, String lastName, String postalCode) {
        waitForUrlPart("checkout-step-one.html");
        type(firstNameField, firstName);
        type(lastNameField, lastName);
        type(postalCodeField, postalCode);
    }

    public void continueToOverview() {
        click(continueButton);
    }

    public void finish() {
        waitForUrlPart("checkout-step-two.html");
        click(finishButton);
    }

    public String errorMessage() {
        return textOf(errorBox);
    }

    public String completeMessage() {
        waitForUrlPart("checkout-complete.html");
        return textOf(completeHeader);
    }
}
