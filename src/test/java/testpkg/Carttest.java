package testpkg;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import basepkg.Baseclass;
import pagepkg.Cartpage;

public class Carttest extends Baseclass {

    private Cartpage cartobj;

    @BeforeMethod
    public void initPage() {
        // Initialize Cartpage before each test
        cartobj = new Cartpage(driver);
    }

    @Test
    public void cartTest() {
        try {
            // Open cart and take screenshot
            String screenshotPath = cartobj.openCartAndScreenshot();

            // ✅ Assert screenshot was created successfully
            Assert.assertNotNull(screenshotPath, "Screenshot path is null. Cart page may not have loaded.");

            System.out.println("Cart screenshot saved at: " + screenshotPath);

        } catch (Exception e) {
            e.printStackTrace();
            // Explicit fail to notify TestNG of failure
            Assert.fail("Cart test failed due to exception: " + e.getMessage());
        }
    }
}
