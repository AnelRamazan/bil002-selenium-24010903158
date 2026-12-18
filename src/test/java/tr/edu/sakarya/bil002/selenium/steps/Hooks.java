package tr.edu.sakarya.bil002.selenium.steps;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import tr.edu.sakarya.bil002.selenium.support.TestContext;

/** Her senaryodan sonra: hata varsa ekran görüntüsü ekler, tarayıcıyı kapatır. */
public class Hooks {

    private final TestContext context;

    public Hooks(TestContext context) {
        this.context = context;
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed() && context.hasDriver()) {
            byte[] png = ((TakesScreenshot) context.driver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(png, "image/png", "hata-ekran-goruntusu");
        }
        context.quit();
    }
}
