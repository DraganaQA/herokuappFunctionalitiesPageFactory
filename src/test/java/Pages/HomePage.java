package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BaseTest {

    public HomePage(){
        PageFactory.initElements(driver,this);
    }

    @FindBy(linkText = "Key Presses")
    WebElement keyPressLinkText;

    @FindBy(linkText = "Forgot Password")
    WebElement forgotPasswordLinkText;

    @FindBy(linkText = "Entry Ad")
    WebElement entryAdLinkText;


    //------------------------------------------


    public void clikOnTheKeyPressLinkText(){
        keyPressLinkText.click();
    }

    public void clickOnForgotPasswordLinkText(){
        forgotPasswordLinkText.click();
    }

    public void clickOnEntryAdLinkText(){
        entryAdLinkText.click();
    }












}
