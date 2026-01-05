package editCustomer;

import base.BaseTests;
import org.testng.annotations.Test;
import pages.EditCustomerPage;
import pages.EditCustomerPageDetaiels;

import static org.testng.Assert.*;

public class EditCustomerTests extends BaseTests {
    @Test
    public void editCustomerTest(){
        EditCustomerPage editCustomerPage = homePage.clickEditCustomer();
        editCustomerPage.setCustomerIdField("28276");
        EditCustomerPageDetaiels editCustomerPageDetaiels = editCustomerPage.clickSubmit();
        assertTrue(editCustomerPageDetaiels.getTitle().contains("Edit Customer"),"Wrong page!");

    }
}
