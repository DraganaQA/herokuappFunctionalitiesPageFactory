package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class EntryAdPage extends BaseTest {

    public EntryAdPage(){
        PageFactory.initElements(driver,this);
    }



    @FindBy(className = "modal-title")
    public WebElement modalWindowTitle;

    @FindBy(xpath = "/html/body/div[2]/div/div[2]/div[2]/div[3]")
    WebElement closeButton;


    //---------------------------------------



    public void clickOnCloseButton(){
        closeButton.click();
    }



}
