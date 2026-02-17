package pagepkg;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.io.FileHandler;

public class Cartpage {

    WebDriver driver;

    @FindBy(id="cartur")
    WebElement cart;

    public Cartpage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // ✅ Returns the full path of the saved screenshot
    public String openCartAndScreenshot() throws Exception {

        // click cart
        cart.click();

        Thread.sleep(3000); // wait page load

        // take screenshot
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);

        // ensure folder exists
        String folderPath = System.getProperty("user.dir") + "/Screenshots";
        File folder = new File(folderPath);
        if (!folder.exists()) {
            folder.mkdirs();
        }

        // timestamped screenshot file
        String filename = "cartpage_" + getTimestamp() + ".png";
        File dest = new File(folder, filename);

        FileHandler.copy(src, dest);

        System.out.println("Screenshot saved successfully at: " + dest.getAbsolutePath());

        return dest.getAbsolutePath();
    }

    // helper method to generate timestamp
    private String getTimestamp() {
        return new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
    }
}
