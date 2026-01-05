package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CustomerRegister {
    private WebDriver driver;
    public CustomerRegister(WebDriver driver){
        this.driver = driver;
    }
    private By message = By.cssSelector("p.heading3");

    public String getMessage(){
        return driver.findElement(message).getText();
    }


}
