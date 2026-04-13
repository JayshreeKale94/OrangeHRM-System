package tests.dashboardtests;

import base.BaseTest;
import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.model.Status;
import jdk.jfr.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.SidebarPage;
import tests.logintests.AdminTestData;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;



public class SidebarTest  extends BaseTest {
    @Test(dataProviderClass = AdminTestData.class,dataProvider = "userdata")
    @Feature("All sidebar Button functionality")
    @Epic("Sidebar menu ")
    @Description("Verify all sidebar button is clickable on Home Page")
    public void verifySidebarButtonsClickable(String username,String password) throws InterruptedException {
        LoginPage loginPage =new LoginPage(driver);
        loginPage.enterUserName(username);
        Allure.step("Entered username", Status.PASSED);
        loginPage.enterPassword(password);
        Allure.step("Entered password",Status.PASSED);
        loginPage.clickOnLoginButton();

        // wait for dashboard
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("dashboard"));

        SidebarPage sidebar = new SidebarPage(driver);
        Assert.assertTrue(sidebar.isSidebarMenuClickable());
        Allure.step("All Sidebar Menu is clickable",Status.PASSED);



    }

}
