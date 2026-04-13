package tests.logintests;

import base.BaseTest;
import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.model.Status;
import jdk.jfr.Description;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;

import java.time.Duration;
// run on command line---mvn test -DsuiteXmlFile=testng.xml

//page object model for every page and stored webelement and perform action
public class LoginTest  extends BaseTest {

    @Test(dataProviderClass=LoginTestData.class,dataProvider = "userData1")
    @Feature("Login Functionality")
    @Epic("Login")
    @Description("Test to verify login functionality")
    public void checkLoginWithValidCredentials(String userName,String password){

    LoginPage loginPage =new LoginPage(driver);
    loginPage.enterUserName(userName);
    Allure.step("Entered username", Status.PASSED);
    loginPage.enterPassword(password);
    Allure.step("Entered password",Status.PASSED);
    loginPage.clickOnLoginButton();
    new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("dashboard"));
    DashboardPage dashboardPage=new DashboardPage(driver);
    Assert.assertTrue(dashboardPage.isUsernameSectionDisplayed());
        Allure.step("Login successful",Status.PASSED);
      //  captureScreenshot("Login Success");

    }
}
