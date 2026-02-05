package selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

//<input data-v-1f99f73c="" class="oxd-input oxd-input--active" name="username" placeholder="Username" autofocus="">
//<input data-v-1f99f73c="" class="oxd-input oxd-input--active" type="password" name="password" placeholder="Password">
//<button data-v-10d463b7="" data-v-0af708be="" type="submit" class="oxd-button oxd-button--medium oxd-button--main orangehrm-login-button"><!----> Login <!----></button>
//B1: Khoi tao trinh duyet
// B2: Dieu huong vao trang login
//B3: Tim cac element, locator(input, button, label...)
//B4: Thao tac voi cac element (nhap du lieu, click button...)
//B5: Verify ket qua (kiem tra dieu kien de biet test case pass/fail)
//B6: Dong trinh duyet va giai phong tai nguyen
public class OrangeHRMLogInTest {
    //    driver la class giup tuong tac voi trinh duyet
    private WebDriver driver;
    private WebDriverWait wait;
    //    URL cua trang login
    private static final String URL = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    //    username input field
//    password input field
//    login button
    private static final String USERNAME = "Admin";
    private static final String PASSWORD = "admin123";

    //    set up moi truong test
// before method: chay truoc moi method test de khoi tao moi truong test
    @BeforeMethod
    public void setUp() {
//        B1: Setup Chrome driver voi WebDriver manager
        WebDriverManager.chromedriver().setup();
//        B2: Cau hinh Chrome
        ChromeOptions options = new ChromeOptions();
//        Mo browser o che do full screen
//        - Dam bao tat ca cac element deu hien thi
//        - Test nhat quan tren moi man hinh
        options.addArguments("--start-maximized");
//        Disable nhung thong bao du thua, de tranh cac element bi mat
        options.addArguments("--disabled-notification");
        options.addArguments("--disabled-infobars");

        driver = new ChromeDriver(options);
//        B3: Co thoi gian doi chrome setup
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }
    @Test(description = "Login thanh cong")
    public void TestLogInSuccess() throws InterruptedException {
//        B1: Truy cap trang web login
        driver.get(URL);
        Thread.sleep(10000);

//        B2: Tim element input username va password
        WebElement usernameField = driver.findElement(By.xpath("//input[@name='username']"));
        usernameField.sendKeys(USERNAME);
        WebElement passwordField = driver.findElement(By.xpath("//input[@name='password']"));
        passwordField.sendKeys(PASSWORD);

//        B3: tim element login va click vao button
        WebElement loginBtn = driver.findElement(By.xpath("//button[@type='submit']"));
        loginBtn.click();
        Thread.sleep(2000);

//        B4: verify ket qua sau khi thao tac login
//        TH1: Kiem tra URL co chua "dashboard" khong
        String currentURL = driver.getCurrentUrl();
        Assert.assertTrue(
                currentURL.contains("dashboard"),
                "URL phai chua 'dashboard' sau khi log in"

        );
    }
//    after method: clean up - dong browser, giai phong tai nguyen
    @AfterMethod
   public void tearDown(){
        if(driver != null){
            driver.quit();
        }
   }











}