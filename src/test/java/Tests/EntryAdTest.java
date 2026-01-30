package Tests;

import Base.BaseTest;
import Pages.EntryAdPage;
import Pages.HomePage;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class EntryAdTest extends BaseTest {

    @BeforeMethod
    public void PageSetUp(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://the-internet.herokuapp.com/");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        homePage = new HomePage();
        entryAdPage = new EntryAdPage();
    }

    @Test
    public void userCanCloseEntryAd() throws InterruptedException {
        homePage.clickOnEntryAdLinkText();
        wait.until(ExpectedConditions.visibilityOf(entryAdPage.modalWindowTitle));
        Assert.assertTrue(entryAdPage.modalWindowTitle.isDisplayed());
        entryAdPage.clickOnCloseButton();
        Assert.assertFalse(entryAdPage.modalWindowTitle.isDisplayed());
    }
}
