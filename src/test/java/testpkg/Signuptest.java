package testpkg;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import basepkg.Baseclass;
import pagepkg.Signuppage;
import utilitypkg.Xcelutility;

public class Signuptest extends Baseclass {

    private Signuppage signupPage;

    @BeforeMethod
    public void initPage() {
        signupPage = new Signuppage(driver);
    }

    @DataProvider(name="signupData")
    public Object[][] getData() throws Exception {
        // ✅ Excel file path
        String path = "C:\\Users\\HP\\Downloads\\Demo.xlsx";

        // Returns 2D array of username/password
        return Xcelutility.getExcelData(path);
    }

    @Test(dataProvider="signupData")
    public void signupTest(String username, String password) {
        try {
            // Open signup modal
            signupPage.clickSignupLink();

            // Enter credentials
            signupPage.enterUsername(username);
            signupPage.enterPassword(password);

            // Click Sign up
            signupPage.clickSignupBtn();

            // Handle alert
            String alertMsg = signupPage.handleAlert();
            System.out.println("Signup alert for " + username + " : " + alertMsg);

            // Optional assertion (example: check alert contains "Sign up successful" or "already exists")
            Assert.assertTrue(alertMsg.contains("Sign up") || alertMsg.contains("already exists"),
                    "Unexpected alert message: " + alertMsg);

            // Wait for modal to close before next iteration
            signupPage.waitForModalClose();

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Signup test failed for user: " + username + " due to exception: " + e.getMessage());
        }
    }
}
