package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EditCustomerPageDetaiels {
    private WebDriver driver;
    public EditCustomerPageDetaiels(WebDriver driver){
        this.driver = driver;
    }
    private By title = By.cssSelector(".heading3");
    public String getTitle(){
        return driver.findElement(title).getText();
    }

}
