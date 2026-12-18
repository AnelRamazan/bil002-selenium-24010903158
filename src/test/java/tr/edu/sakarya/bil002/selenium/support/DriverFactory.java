package tr.edu.sakarya.bil002.selenium.support;

import java.time.Duration;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/**
 * Tarayıcıyı oluşturur. Sürücü dosyasını Selenium Manager kendisi indirir.
 *
 * <p>Ayarlar (mvn komutuna -D ile verilir):
 * <ul>
 *   <li>-Dbrowser=chrome (varsayılan) veya firefox</li>
 *   <li>-Dheadless=true (varsayılan) veya false</li>
 * </ul>
 */
public final class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver create() {
        String browser = System.getProperty("browser", "chrome").toLowerCase(Locale.ROOT);
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "true"));

        WebDriver driver;
        if ("firefox".equals(browser)) {
            FirefoxOptions options = new FirefoxOptions();
            if (headless) {
                options.addArguments("-headless");
            }
            options.addArguments("--width=1920", "--height=1080");
            driver = new FirefoxDriver(options);
        } else {
            ChromeOptions options = new ChromeOptions();
            if (headless) {
                options.addArguments("--headless=new");
            }
            options.addArguments("--window-size=1920,1080", "--no-sandbox", "--disable-dev-shm-usage");
            Map<String, Object> prefs = new HashMap<>();
            prefs.put("credentials_enable_service", false);
            prefs.put("profile.password_manager_enabled", false);
            prefs.put("profile.password_manager_leak_detection", false);
            options.setExperimentalOption("prefs", prefs);
            driver = new ChromeDriver(options);
        }
        // Örtük (implicit) bekleme kapalı: yalnızca açık (explicit) beklemeler kullanılır.
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        return driver;
    }
}
