package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private WebDriver driver;

    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    private By userId = By.name("uid");
    private By password = By.name("password");
    private By loginButton = By.name("btnLogin");

    public void enterUserId(String id){
        driver.findElement(userId).sendKeys(id);
    }

    public void enterPassword(String pass){
        driver.findElement(password).sendKeys(pass);
    }

    public HomePage clickLogin(){
        driver.findElement(loginButton).click();
        return new HomePage(driver);
    }
}
