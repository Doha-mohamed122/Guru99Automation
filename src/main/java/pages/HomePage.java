package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private WebDriver driver;
    public HomePage(WebDriver driver){
        this.driver = driver;
    }

    public NewCustomerPage clickNewCustomer(){
        clickLink("New Customer");
        return new NewCustomerPage(driver);
    }
    public EditCustomerPage clickEditCustomer(){
        clickLink("Edit Customer");
        return new EditCustomerPage(driver);
    }
    public DeleteCustomerPage clickDeleteCustomer(){
        clickLink("Delete Customer");
        return  new DeleteCustomerPage(driver);
    }

    public  NewAccountPage clickNewAccount(){
        clickLink("New Account");
        return new NewAccountPage(driver);
    }
    public  void clickLink(String linkText){
        driver.findElement(By.linkText(linkText)).click();

    }

}
