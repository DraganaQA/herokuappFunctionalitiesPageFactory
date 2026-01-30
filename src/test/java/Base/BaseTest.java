package Base;

import Pages.EntryAdPage;
import Pages.ForgotPasswordPage;
import Pages.HomePage;
import Pages.KeyPressesPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;


public class BaseTest {

    public static WebDriver driver;
    public WebDriverWait wait;
    public HomePage homePage;
    public KeyPressesPage keyPressesPage;
    public ForgotPasswordPage forgotPasswordPage;
    public EntryAdPage entryAdPage;





    @BeforeClass
    public void SetUp(){
        WebDriverManager.chromedriver().setup();
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
