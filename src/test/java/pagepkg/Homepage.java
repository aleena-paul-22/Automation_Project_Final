package pagepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Homepage {

    WebDriver driver;
    WebDriverWait wait;

    // PRODUCT STORE logo
    @FindBy(id="nava")
    WebElement productStoreLogo;

    // Samsung product
    @FindBy(xpath="//a[contains(text(),'Samsung galaxy s6')]")
    WebElement samsungProduct;

    // Add to cart
    @FindBy(xpath="//a[text()='Add to cart']")
    WebElement addToCart;

    public Homepage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // logo verification
    public boolean verifyLogo() {
        return productStoreLogo.isDisplayed();
    }

    // product select + add cart
    public void selectProductAndAddCart() throws Exception {

        Thread.sleep(2000);

        samsungProduct.click();

        Thread.sleep(2000);

        addToCart.click();

        Thread.sleep(2000);
    }
}