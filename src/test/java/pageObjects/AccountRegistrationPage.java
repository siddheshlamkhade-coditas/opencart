package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage{
    public AccountRegistrationPage(WebDriver driver){
        super(driver);
    }

    @FindBy(xpath = "//*[@id='input-firstname']")
    WebElement txtFirstName;

    @FindBy(xpath = "//*[@id='input-lastname']")
    WebElement txtLastName;

    @FindBy(xpath = "//*[@id='input-email']")
    WebElement txtEmail;

    @FindBy(xpath = "//*[@id='input-telephone']")
    WebElement txtTelephone;

    @FindBy(xpath = "//*[@id='input-password']")
    WebElement txtPassword;

    @FindBy(xpath = "//*[@id='input-confirm']")
    WebElement txtConfirmPassword;

    @FindBy(xpath = "//input[@name='agree']")
    WebElement chkdPolicy;

    @FindBy(xpath = "//input[@value='Continue']")
    WebElement btnContinue;

    @FindBy(xpath = "//h1[normalize-space()='Your Account Has Been Created!']")
    WebElement msgConfirmation;

    public void setFirstName(String fname){
        txtFirstName.sendKeys(fname);
    }

    public void setLastName(String lname){
        txtLastName.sendKeys(lname);
    }

    public void setEmail(String email){
        txtEmail.sendKeys(email);
    }

    public void setTelephone(String telephone){
        txtTelephone.sendKeys(telephone);
    }

    public void setPassword(String password){
        txtPassword.sendKeys(password);
    }

    public void setConfirmPassword(String password){
        txtConfirmPassword.sendKeys(password);
    }

    public void setPrivacyPolicy(){
        chkdPolicy.click();
    }

    public void clickContinue(){
        btnContinue.click();
    }
    public String getConfirmationMsg(){
        try {
            return msgConfirmation.getText();
        }catch (Exception e){
            return e.getMessage();
        }
    }
}
