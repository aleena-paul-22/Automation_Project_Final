package testpkg;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import basepkg.Baseclass;
import pagepkg.Loginpage;

public class Logintest extends Baseclass {

    private Loginpage loginobj;

    @BeforeMethod
    public void initPage() {
        loginobj = new Loginpage(driver);
    }

    @Test
    public void loginTest() {
        try {
            // Call login method with credentials
            loginobj.login("demo_user123", "demo123");

            // ⭐ Verification: After login, the "Log out" button should appear
            boolean isLoggedIn = driver.findElements(
                    org.openqa.selenium.By.id("logout2")
            ).size() > 0;

            Assert.assertTrue(isLoggedIn, "Login failed: Log out button not found");

            System.out.println("Login successful");

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Login test failed due to exception: " + e.getMessage());
        }
    }
}
