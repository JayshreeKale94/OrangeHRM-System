package tests.admintests;

import base.BaseTest;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.model.Status;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AdminPage;
import pages.LoginPage;
import tests.logintests.AdminTestData;

public class AdminTest  extends BaseTest {

    @Test(dataProviderClass = AdminTestData.class,dataProvider = "userdata")
    @Feature("Admin Button functionality")
    @Epic("Admin Page")
    @Description("Verify Admin button is visible and clickable on Home Page")
    public void verifyAdminPageOpen(String username,String password){

        LoginPage loginPage =new LoginPage(driver);
        //login page
        loginPage.enterUserName(username);
        //Allure.step("Entered username", Status.PASSED);
        loginPage.enterPassword(password);
        //Allure.step("Entered password",Status.PASSED);
        loginPage.clickOnLoginButton();

        AdminPage adminPage=new AdminPage(driver);

        Assert.assertTrue(adminPage.isAdminButtonDisplayed());
        Allure.step("Admin button is displayed and clicked",Status.PASSED);

        Assert.assertTrue(adminPage.isHeaderNavDisplayedAnsOpened());
        Allure.step("Navigation Bar is opened and clicked",Status.PASSED);
        Assert.assertTrue(adminPage.isAddAndResentButtonWorking(),"Button Is not Working");

    }
}
