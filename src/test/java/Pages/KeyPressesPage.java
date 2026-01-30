package Pages;

import Base.BaseTest;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class KeyPressesPage extends BaseTest {

    public KeyPressesPage(){
        PageFactory.initElements(driver,this);
    }

    @FindBy(id = "target")
    WebElement inputField;

    @FindBy(id = "result")
    public WebElement inputMessage;



    //--------------------------------------

    public void inputKeyIntoInputField(Keys inputKey){
        inputField.clear();
        inputField.sendKeys(inputKey);
    }

}

