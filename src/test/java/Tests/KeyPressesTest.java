package Tests;

import Base.BaseTest;
import Pages.HomePage;
import Pages.KeyPressesPage;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class KeyPressesTest extends BaseTest {

    @BeforeMethod
    public void pageSetUp(){
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://the-internet.herokuapp.com/");

        homePage = new HomePage();
        keyPressesPage = new KeyPressesPage();

    }

    @Test
    public void userCanClickOnKeyPressesLinkText(){

        homePage.clikOnTheKeyPressLinkText();
        keyPressesPage.inputKeyIntoInputField(Keys.SPACE);
        Assert.assertTrue(keyPressesPage.inputMessage.isDisplayed());
    }




}
