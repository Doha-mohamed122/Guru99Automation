package deleteCustomer;

import base.BaseTests;
import org.testng.annotations.Test;
import pages.DeleteCustomerPage;
import static org.testng.Assert.*;
public class DeleteCustomerTests extends BaseTests {
    @Test
    public void deleteCustomerTest(){
        DeleteCustomerPage deleteCustomerPage = homePage.clickDeleteCustomer();
        deleteCustomerPage.setCustomerIdField("53322");
        deleteCustomerPage.ClickButton();
        assertEquals(deleteCustomerPage.alert_getText(),"Do you really want to delete this Customer?");
        deleteCustomerPage.alert_clickToAccept();
    }
}
