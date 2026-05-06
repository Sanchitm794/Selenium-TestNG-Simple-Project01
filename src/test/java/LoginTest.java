import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

/**
 * LoginTest class
 * @author Sanchit Mahajan
 */
public class LoginTest extends BaseTest {

    @Test
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("admin@yourdomain.com");
        loginPage.enterPassword("admin123");
        loginPage.clickLogin();
        System.out.println("Title of the page is : " + driver.getTitle());
        Assert.assertEquals(driver.getTitle(), "Just a moment...");
    }

}
