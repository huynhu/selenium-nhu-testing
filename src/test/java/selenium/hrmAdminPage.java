package selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeMethod;

public class hrmAdminPage {
    private WebDriver driver;
    private WebElement element;
    private WebDriverWait wait;

    private static final String URL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    private static final String USERNAME = "Admin";
    private static final String PWD = "admin123";

    private WebDriverManager webDriverManager;
    @BeforeMethod
    public void setup(){

    }


}
