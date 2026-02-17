package testpkg;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import basepkg.Baseclass;
import pagepkg.Homepage;

public class Hometest extends Baseclass {

    private Homepage homeobj;

    @BeforeMethod
    public void initPage() {
        homeobj = new Homepage(driver);
    }

    @Test
    public void productTest() {
        try {
            // ⭐ Verify page title
            String actualTitle = driver.getTitle();
            Assert.assertEquals(actualTitle, "STORE", "Page title mismatch");

            // ⭐ Verify logo is displayed
            Assert.assertTrue(homeobj.verifyLogo(), "Product Store logo is not displayed");

            // ⭐ Select product and add to cart
            homeobj.selectProductAndAddCart();

            System.out.println("Product added to cart successfully");

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Home test failed due to exception: " + e.getMessage());
        }
    }
}

