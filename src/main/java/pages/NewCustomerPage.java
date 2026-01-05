package pages;

import org.openqa.selenium.*;


public class NewCustomerPage {
    private WebDriver driver;
    public NewCustomerPage(WebDriver driver){
        this.driver = driver;
    }
    private By customerName = By.name("name");
    private By Address = By.name("addr");
    private By city = By.name("city");
    private By state = By.name("state");
    private By PIN = By.name("pinno");
    private By mobileNumber = By.name("telephoneno");
    private By email = By.name("emailid");
    private By password = By.name("password");
    private By submitButton = By.name("sub");
    private By resetButton = By.name("res");
    private By dateInput = By.id("dob");

    public void setCustomerNameField(String name){
        driver.findElement(customerName).sendKeys(name);
    }
    public void setDateInputField(String date){
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "var dob = document.getElementById('dob');" +
                        "dob.focus();" +
                        "dob.value='" + date + "';" +
                        "dob.dispatchEvent(new Event('input'));" +
                        "dob.dispatchEvent(new Event('change'));" +
                        "dob.blur();"
        );
    }


    public void setAddressField(String address){
        driver.findElement(Address).sendKeys(address);
    }
    public void setCityField(String City){
        driver.findElement(city).sendKeys(City);
    }
    public void setStateField(String State){
        driver.findElement(state).sendKeys(State);
    }
    public void setPINField(String pin){
        driver.findElement(PIN).sendKeys(pin);
    }
    public void setMobileNumberField(String mobile){
        driver.findElement(mobileNumber).sendKeys(mobile);
    }
    public void setEmailField(String Email){
        driver.findElement(email).sendKeys(Email);
    }
    public void setPasswordField(String pass){
        driver.findElement(password).sendKeys(pass);
    }
    public CustomerRegister clickSubmit(){
        driver.findElement(submitButton).click();
        return new CustomerRegister(driver);
    }
    public void clickRestart(){
        driver.findElement(resetButton).click();
    }


}
