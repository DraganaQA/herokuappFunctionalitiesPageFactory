package Tests;

import Base.BaseTest;
import Pages.ForgotPasswordPage;
import Pages.HomePage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ForgotPasswordTest extends BaseTest {

    @BeforeMethod
    public void PageSetUp(){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://the-internet.herokuapp.com/");
        homePage = new HomePage();
        forgotPasswordPage = new ForgotPasswordPage();
    }

    @Test
    public void userCanRetrieveForgottenPassword(){
        homePage.clickOnForgotPasswordLinkText();
        forgotPasswordPage.inputEMailIntoEmailField("user@user.com");
        forgotPasswordPage.clickOnRetrievePasswordButton();
        String expectedURL = "https://the-internet.herokuapp.com/forgot_password";
        Assert.assertTrue(driver.getCurrentUrl().equals(expectedURL));
        Assert.assertTrue(expectedURL.contains("forgot_password"));
    }
}
