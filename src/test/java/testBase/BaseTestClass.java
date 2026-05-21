package testBase;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseTestClass {
    // All Reusable Components
    public WebDriver driver;
    public Logger logger;
    public Properties properties;

    @BeforeClass
    @Parameters( {"os","browser"} )
    public void setup(String os, String browser) throws IOException { //setting up test environment: Launching the browser, navigating to the application URL
        logger = LogManager.getLogger(this.getClass());  // we are getting current class name
        properties=new Properties();
        FileReader file=  new FileReader("src/test/resources/config.properties");
        properties.load(file);

        switch (browser.toLowerCase()){
            case "chrome" : driver=new ChromeDriver();
            break;
            case "edge" : driver= new EdgeDriver();
            break;
            case "firefox" : driver = new FirefoxDriver();
            break;
            default: System.out.println("Invalid browser name ");
            return;
        }

        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(properties.getProperty("appUrl"));
        driver.manage().window().maximize();
    }
    @AfterClass
    public void tearDown(){         // closing the browser, cleaning up resources, etc.
        driver.quit();
    }

    public String randomString(){
        String generatedString= RandomStringUtils.randomAlphabetic(5);
        return generatedString;
    }
    public String randomNumber(){
        String generatedNumber=RandomStringUtils.randomNumeric(10);
        return generatedNumber;
    }
    public String randomAlphaNumeric(){
        String generatedAlphaNumeric=RandomStringUtils.randomAlphanumeric(10);
        return generatedAlphaNumeric;
    }
}
