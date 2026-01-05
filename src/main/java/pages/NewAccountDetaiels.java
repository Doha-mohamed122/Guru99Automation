package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NewAccountDetaiels {
    private WebDriver driver;
    public NewAccountDetaiels(WebDriver driver){
        this.driver = driver;
    }
    private By message = By.xpath("//p[@class='heading3']");

    public String getMessage (){
        return  driver.findElement(message).getText();
    }
}
