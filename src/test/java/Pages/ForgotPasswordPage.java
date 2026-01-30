package Pages;

import Base.BaseTest;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ForgotPasswordPage extends BaseTest {

    public ForgotPasswordPage(){
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "email")
    WebElement eMailField;

    @FindBy(css = ".icon-2x.icon-signin")
    WebElement retrievePasswordButton;




    //-------------------------------------------------

    public void inputEMailIntoEmailField(String email){
        eMailField.clear();
        eMailField.sendKeys(email);
    }

    public void clickOnRetrievePasswordButton(){
        retrievePasswordButton.click();
    }

}
