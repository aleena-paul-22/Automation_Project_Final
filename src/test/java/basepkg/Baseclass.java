package basepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class Baseclass {

    public WebDriver driver;

    @BeforeTest
    public void setup() {
        // ✅ Chrome options (optional but recommended)
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");          // start maximized
        options.addArguments("--disable-notifications");    // disable pop-ups
        options.addArguments("--remote-allow-origins=*");   // fix recent ChromeDriver origin issue

        // Initialize driver
        driver = new ChromeDriver(options);

        // ⭐ Implicit wait (10 sec)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Open Demoblaze site
        driver.get("https://www.demoblaze.com/");
    }

    @AfterTest
    public void teardown() {
        if (driver != null) {
            driver.quit();
            driver = null; // avoid memory leaks in longer test suites
        }
    }
}
