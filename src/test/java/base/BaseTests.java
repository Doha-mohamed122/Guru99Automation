package base;
import org.testng.annotations.AfterMethod;
import pages.HomePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import pages.LoginPage;

public class BaseTests {
    protected WebDriver driver;
    protected HomePage homePage;
    @BeforeMethod
    public void setUp(){
        driver = new ChromeDriver();
        driver.get("https://demo.guru99.com/V4/");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUserId("mngr651085");
        loginPage.enterPassword("hegeved");

        homePage = loginPage.clickLogin();
    }

    @AfterMethod
    public void tearDown(){
        driver.quit();
    }
}
