package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Loginpage {

    WebDriver driver;
    WebDriverWait wait;

    // Login button (top menu)
    @FindBy(id="login2")
    WebElement login;

    // Username field
    @FindBy(id="loginusername")
    WebElement username;

    // Password field
    @FindBy(id="loginpassword")
    WebElement password;

    // Login submit button
    @FindBy(xpath="//button[text()='Log in']")
    WebElement loginbtn;

    public Loginpage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ⭐ Perform login
    public void login(String un, String pass) {
        try {
            // Wait and click login button to open modal
            wait.until(ExpectedConditions.elementToBeClickable(login)).click();

            // Wait for username field to be visible
            wait.until(ExpectedConditions.visibilityOf(username));
            username.clear();
            username.sendKeys(un);

            password.clear();
            password.sendKeys(pass);

            // Click login submit button
            wait.until(ExpectedConditions.elementToBeClickable(loginbtn)).click();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
