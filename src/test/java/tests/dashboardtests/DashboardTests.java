package tests.dashboardtests;

import base.BaseTest;
import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.model.Status;
import jdk.jfr.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.AdminPage;
import pages.DashboardPage;
import pages.LoginPage;
import tests.logintests.AdminTestData;
import tests.logintests.LoginTestData;

import java.time.Duration;
import java.util.List;
import java.util.logging.Logger;

public class DashboardTests extends BaseTest {

    @Test(dataProviderClass= DashboardTestData.class,dataProvider = "userData1")
    @Feature("Login Functionality")
    @Epic("Login")
    @Description("Test to verify login functionality")
    public void verifyUpgradeButton(String username,String password){

        LoginPage loginPage =new LoginPage(driver);
        loginPage.enterUserName(username);
        Allure.step("Entered username", Status.PASSED);
        loginPage.enterPassword(password);
        Allure.step("Entered password",Status.PASSED);
        loginPage.clickOnLoginButton();

        // wait for dashboard
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("dashboard"));

        DashboardPage dashboardPage=new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isUsernameSectionDisplayed());
        Allure.step("Login successful",Status.PASSED);

        Assert.assertTrue(dashboardPage.isUpgradeButtonDisplayed(),"Upgrade button is NOT displayed");
        Allure.step("upgrade page open",Status.PASSED);

        Assert.assertTrue(dashboardPage.isUserDropdownVisibleAndEnabled());
        Allure.step("User icon button displayed And enabled",Status.PASSED);
        dashboardPage.isUserDropdownClickable(driver);
        Assert.assertTrue(dashboardPage.isUserDropdownClickable(driver));
        Allure.step("User dropdown is open after click", Status.PASSED);


    }



    @Test(dataProviderClass = AdminTestData.class,dataProvider = "userdata")
    @Feature("Admin Button functionality")
    @Epic("Admin Page")
    @Description("Verify Admin button is visible and clickable on Home Page")
    public void verifyAdminButtonVisible(String username,String password){

        LoginPage loginPage =new LoginPage(driver);
        //login page
        loginPage.enterUserName(username);
        //Allure.step("Entered username", Status.PASSED);
        loginPage.enterPassword(password);
        //Allure.step("Entered password",Status.PASSED);
        loginPage.clickOnLoginButton();

        // wait for dashboard
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("dashboard"));
        DashboardPage dashboardPage=new DashboardPage(driver);

        Assert.assertTrue(dashboardPage.isAdminButtonDisplayed(),"Admin button is NOT displayed");


        Allure.step("Admin button is displayed",Status.PASSED);


    }

    @Test(dataProviderClass = AdminTestData.class,dataProvider = "userdata")
    @Feature("Pim Button functionality")
    @Epic("Pim Page")
    @Description("Verify Pim button is visible and clickable on Home Page")
    public void verifyPimButton(String username,String password){

        LoginPage loginPage =new LoginPage(driver);
        loginPage.enterUserName(username);
        Allure.step("Entered username", Status.PASSED);
        loginPage.enterPassword(password);
        Allure.step("Entered password",Status.PASSED);
        loginPage.clickOnLoginButton();

        // wait for dashboard
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("dashboard"));

        DashboardPage dashboardPage=new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isUsernameSectionDisplayed());
        Allure.step("Login successful",Status.PASSED);

        Assert.assertTrue(dashboardPage.isPimButtonDisplayed(),"Pim button is NOT displayed");
        Allure.step("Pim page open",Status.PASSED);

    }

    @Test(dataProviderClass = AdminTestData.class,dataProvider = "userdata")
    @Feature("Leave Button functionality")
    @Epic("Leave Page")
    @Description("Verify Leave button is visible and clickable on Home Page")
    public void verifyLeaveButton(String username,String password){

        LoginPage loginPage =new LoginPage(driver);
        loginPage.enterUserName(username);
        Allure.step("Entered username", Status.PASSED);
        loginPage.enterPassword(password);
        Allure.step("Entered password",Status.PASSED);
        loginPage.clickOnLoginButton();

        // wait for dashboard
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("dashboard"));

        DashboardPage dashboardPage=new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isUsernameSectionDisplayed());
        Allure.step("Login successful",Status.PASSED);

        Assert.assertTrue(dashboardPage.isLeaveButtonDisplayed(),"Leave button is NOT displayed");
        Allure.step("Leave page open",Status.PASSED);

    }

    @Test(dataProviderClass = AdminTestData.class,dataProvider = "userdata")
    @Feature("Time Button functionality")
    @Epic("Time Page")
    @Description("Verify Time button is visible and clickable on Home Page")
    public void verifyTimeButton(String username,String password){

        LoginPage loginPage =new LoginPage(driver);
        loginPage.enterUserName(username);
        Allure.step("Entered username", Status.PASSED);
        loginPage.enterPassword(password);
        Allure.step("Entered password",Status.PASSED);
        loginPage.clickOnLoginButton();

        // wait for dashboard
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("dashboard"));

        DashboardPage dashboardPage=new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isUsernameSectionDisplayed());
        Allure.step("Login successful",Status.PASSED);

        Assert.assertTrue(dashboardPage.isTimeButtonDisplayed(),"Time button is NOT displayed");
        Allure.step("Time page open",Status.PASSED);

    }

    @Test(dataProviderClass = AdminTestData.class,dataProvider = "userdata")
    @Feature("Recruitment Button functionality")
    @Epic("Recruitment Page")
    @Description("Verify Recruitment button is visible and clickable on Home Page")
    public void verifyRecruitmentButton(String username,String password){

        LoginPage loginPage =new LoginPage(driver);
        loginPage.enterUserName(username);
        Allure.step("Entered username", Status.PASSED);
        loginPage.enterPassword(password);
        Allure.step("Entered password",Status.PASSED);
        loginPage.clickOnLoginButton();

        // wait for dashboard
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("dashboard"));

        DashboardPage dashboardPage=new DashboardPage(driver);
        Assert.assertTrue(dashboardPage.isUsernameSectionDisplayed());
        Allure.step("Login successful",Status.PASSED);

        Assert.assertTrue(dashboardPage.isRecruitmentButtonDisplayed(),"Recruitment button is NOT displayed");
        Allure.step("Recruitment page open",Status.PASSED);

    }

}




