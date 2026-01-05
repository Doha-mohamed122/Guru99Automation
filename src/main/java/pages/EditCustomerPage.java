package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EditCustomerPage {
    private WebDriver driver;
    public EditCustomerPage(WebDriver driver){
        this.driver = driver;
    }
    public By customerId = By.name("cusid");
    public By submitButton = By.name("AccSubmit");
    public By resetButton = By.name("res");

    public void setCustomerIdField(String id){
        driver.findElement(customerId).sendKeys(id);
    }
    public EditCustomerPageDetaiels clickSubmit(){
        driver.findElement(submitButton).click();
        return new EditCustomerPageDetaiels(driver);
    }
    public void clickReset(){
        driver.findElement(resetButton).click();
    }

}
