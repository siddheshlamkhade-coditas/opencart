package testCases;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseTestClass;

public class AccountRegistrationTest extends BaseTestClass {
    @Test
    public void testAccountRegistration_ValidCredentials_Success() {
        logger.info("****Starting TC001_Account_Registration_Test****");
        HomePage homePage= new HomePage(driver);
        homePage.clickMyAccount();
        logger.info("****clicked on myaccount****");
        homePage.clickRegister();
        logger.info("****clicked on register button****");

        AccountRegistrationPage registrationPage= new AccountRegistrationPage(driver);
        registrationPage.setFirstName(randomString().toUpperCase());
        registrationPage.setLastName(randomString().toUpperCase());
        registrationPage.setEmail(randomString()+"@gmail.com");
        registrationPage.setTelephone(randomNumber());

        String password= randomAlphaNumeric();
        registrationPage.setPassword(password);
        registrationPage.setConfirmPassword(password);

        registrationPage.setPrivacyPolicy();
        registrationPage.clickContinue();
        String confirmationMsg= registrationPage.getConfirmationMsg();
        Assert.assertEquals(confirmationMsg,"Your Account Has Been Created!");
    }
}
