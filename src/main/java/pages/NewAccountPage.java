package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class NewAccountPage {
    private WebDriver driver;
    public NewAccountPage(WebDriver driver){
        this.driver = driver;
    }
    private By customerId = By.name("cusid");
    private By accountType = By.name("selaccount");
    private By initialDeposit = By.name("inideposit");
    private By submit = By.name("button2");

    public void setCustomerIdField(String id){
        driver.findElement(customerId).sendKeys(id);
    }

    public void selectFromDropDown(String option){
        findDropDownElement().selectByVisibleText(option);
    }
    public List<String> getSelectedOption(){
        List<WebElement> optionsElements = findDropDownElement().getAllSelectedOptions();
        List<String> optionText = new ArrayList<>();
        for (WebElement element : optionsElements){
            optionText.add(element.getText());
        }
        return optionText;
    }
    public Select findDropDownElement(){
        return new Select(driver.findElement(accountType));

    }

    public void setInitialDepositField(String deposit){
        driver.findElement(initialDeposit).sendKeys(deposit);
    }
    public NewAccountDetaiels clickSubmit(){
        driver.findElement(submit).click();
        return new NewAccountDetaiels(driver);
    }
}
