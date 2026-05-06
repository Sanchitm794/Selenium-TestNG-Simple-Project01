package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * LoginPage class
 * @author Sanchit Mahajan
 */
public class LoginPage {

    private WebDriver driver;

    @FindBy(id="Email")
    WebElement usernameTextbox;

    @FindBy(id="Password")
    WebElement passwordTextbox;

    @FindBy(xpath="//button[@type='submit']")
    WebElement loginButton;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void enterUsername(String username) {
        usernameTextbox.clear();
        usernameTextbox.sendKeys(username);
    }

    public void enterPassword(String password) {

        passwordTextbox.clear();
        passwordTextbox.sendKeys(password);
    }

    public void clickLogin() {
    loginButton.click();
    }
}
