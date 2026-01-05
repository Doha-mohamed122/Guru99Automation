package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DeleteCustomerPage {
    private WebDriver driver;
    public DeleteCustomerPage(WebDriver driver){
        this.driver = driver;
    }
    private By customerId = By.name("cusid");
    private By clickButton = By.name("AccSubmit");
    private By resetButton = By.name("res");
    private By reqMessage = By.id("message14");

    public void setCustomerIdField(String id){
        driver.findElement(customerId).sendKeys(id);
    }
    public void ClickButton(){
        driver.findElement(clickButton).click();
    }
    public String getMessage(){
        return driver.findElement(reqMessage).getText();
    }
    public void alert_clickToAccept(){
        driver.switchTo().alert().accept();
    }
    public void alert_clickToDismiss(){
        driver.switchTo().alert().dismiss();
    }
    public String alert_getText(){
        return driver.switchTo().alert().getText();
    }
}
