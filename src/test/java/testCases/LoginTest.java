package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseTestClass;

public class LoginTest extends BaseTestClass {
    @Test
    public void verifyLogin_validCredentials_Success() {
        logger.info("****Starting TC_002_Login Test****");
        HomePage homePage=new HomePage(driver);
        homePage.clickMyAccount();
        homePage.clickLogin();

        LoginPage loginPage=new LoginPage(driver);

        // Use credentials from config.properties.
        loginPage.setEmail(properties.getProperty("email"));
        loginPage.setPassword(properties.getProperty("password"));
        loginPage.clickLogin();

        MyAccountPage myAccountPage=new MyAccountPage(driver);
        boolean targetPage= myAccountPage.isMyAccountPageExists();
        Assert.assertTrue(targetPage, "Login was failed");

        logger.info("****Finished TC_002_Login Test****");
    }
}
