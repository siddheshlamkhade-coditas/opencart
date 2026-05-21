package pageObjects;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class BasePage {

    WebDriver driver;

    public BasePage(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);  // initiates the driver
    }
}
// parent of all page classes
// because for every page object class we would have had to create this constuctor which initiliases pagefactory
// But here in this I have written reusable code which can be used in its child classes(page classes)