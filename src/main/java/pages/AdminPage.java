package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class AdminPage {
    WebDriver driver;

    @FindBy(css = "a[href*='viewAdminModule']")
    private WebElement adminButton;

    @FindBy(xpath = "//label[text()='Username']/following::input[1]")
    private WebElement textBoxName;

    @FindBy(css=".oxd-icon.bi-caret-down-fill.oxd-select-text--arrow")
    private WebElement userRoleDropDown;

    public AdminPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    // Check if displayed and then click
    public boolean isAdminButtonDisplayed() {
        try {
            if (adminButton.isDisplayed()&& adminButton.isEnabled()) {//only check
                adminButton.click();//only action
                return true;
            }
        } catch (NoSuchElementException e) {
            return false;
        }
return false;
    }

    //header nav bar

    public boolean isHeaderNavDisplayedAnsOpened(){
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

            List<WebElement> navMenu = driver.findElements(
                    By.cssSelector("nav.oxd-topbar-body-nav ul li.oxd-topbar-body-nav-tab span")
            );

            System.out.println("Total menus: " + navMenu.size());

//  Get all menu names as Strings
            List<String> menuNames = new ArrayList<>();

            for (WebElement e : navMenu) {
                menuNames.add(e.getText().trim());
            }

            for (String navUlList : menuNames) {
                System.out.println("Clicking menu: " + navUlList);
                WebElement menu = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//span[normalize-space()='" + navUlList + "']")
                ));   // use dynamic XPath with menu names to locate elements instead of storing WebElements to avoid stale element exceptions

                menu.click();
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean isAddAndResentButtonWorking(){
        try{
            WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("oxd-form")));
            textBoxName.sendKeys("ABC");
            userRoleDropDown.click();

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return  false;
        }
    }
}


