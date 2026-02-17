package pagepkg;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class Signuppage {

    WebDriver driver;
    WebDriverWait wait;

    public Signuppage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @FindBy(id="signin2")
    WebElement signupLink;

    @FindBy(id="sign-username")
    WebElement username;

    @FindBy(id="sign-password")
    WebElement password;

    @FindBy(xpath="//button[text()='Sign up']")
    WebElement signupBtn;

    @FindBy(id="signInModal")
    WebElement signupModal;

    // Click signup link to open modal
    public void clickSignupLink() {
        wait.until(ExpectedConditions.elementToBeClickable(signupLink)).click();
    }

    // Enter username
    public void enterUsername(String uname) {
        wait.until(ExpectedConditions.visibilityOf(username));
        username.clear();
        username.sendKeys(uname);
    }

    // Enter password
    public void enterPassword(String pass) {
        wait.until(ExpectedConditions.visibilityOf(password));
        password.clear();
        password.sendKeys(pass);
    }

    // Click signup button
    public void clickSignupBtn() {
        wait.until(ExpectedConditions.elementToBeClickable(signupBtn)).click();
    }

    // Handle alert and return message
    public String handleAlert() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String msg = alert.getText();
        alert.accept();
        return msg;
    }

    // Wait for modal to disappear (important for stability)
    public void waitForModalClose() {
        wait.until(ExpectedConditions.invisibilityOf(signupModal));
    }
}
