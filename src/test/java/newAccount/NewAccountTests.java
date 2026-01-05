package newAccount;

import base.BaseTests;
import org.testng.annotations.Test;
import pages.NewAccountDetaiels;
import pages.NewAccountPage;

import static org.testng.Assert.assertTrue;

public class NewAccountTests extends BaseTests {
    @Test
    public void newAccountTests(){
        String option = "Savings";
        NewAccountPage newAccountPage = homePage.clickNewAccount();
        newAccountPage.setCustomerIdField("28276");
        newAccountPage.selectFromDropDown(option);
        var selectedOptions = newAccountPage.getSelectedOption();
        assertTrue(selectedOptions.contains(option),"The option is not selected");
        newAccountPage.setInitialDepositField("700000");
        NewAccountDetaiels newAccountDetaiels = newAccountPage.clickSubmit();
        assertTrue(newAccountDetaiels.getMessage().contains("Account Generated Successfully!!!"),
                "Wrong page..");

    }
}
