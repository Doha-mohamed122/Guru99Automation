package newCustomer;

import base.BaseTests;
import org.testng.annotations.Test;
import pages.CustomerRegister;
import pages.NewCustomerPage;
import static org.testng.Assert.*;
public class NewCustomerTests extends BaseTests {
   @Test
    public void enterCustomerIdTest(){
       NewCustomerPage newCustomer = homePage.clickNewCustomer();
       newCustomer.setCustomerNameField("doha");
       newCustomer.setDateInputField("2003-11-07");
       newCustomer.setAddressField("cairoEgypt");
       newCustomer.setCityField("cairo");
       newCustomer.setStateField("cairo");
       newCustomer.setPINField("111111");
       newCustomer.setMobileNumberField("01149983833");
       newCustomer.setEmailField("dohamohameddohaa@gmail.com");//ID: 28276
       newCustomer.setPasswordField("123456");
       CustomerRegister customerRegister = newCustomer.clickSubmit();
       assertTrue(customerRegister.getMessage().contains("Customer Registered Successfully!!!"));




   }

}
