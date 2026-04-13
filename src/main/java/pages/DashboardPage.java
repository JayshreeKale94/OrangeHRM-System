package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DashboardPage {
    WebDriver driver;

    @FindBy(using = "oxd-userdropdown",how = How.CLASS_NAME)
    private WebElement usernameSection;

    @FindBy(using = "orangehrm-upgrade-link",how=How.CLASS_NAME)
    private WebElement upgradeButton;

    @FindBy(css = "a[href*='viewAdminModule']")
    private WebElement adminButton;

    @FindBy(css = "a[href*='viewPimModule']")
    private WebElement pimButton;

    @FindBy(css = "a[href*='viewLeaveModule']")
    private WebElement leaveButton;

    @FindBy(css = "a[href*='viewTimeModule']")
    private WebElement timeButton;

    @FindBy(css = "a[href*='viewRecruitmentModule']")
    private WebElement recruitmentButton;

    @FindBy(css = ".oxd-userdropdown-tab")
    private WebElement userIconDropdown;

    @FindBy(css = ".oxd-dropdown-menu")
    private WebElement userDropdownMenu;

    public DashboardPage(WebDriver driver){
       this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    public boolean isUserDropdownVisibleAndEnabled(){
        try {
        return userIconDropdown.isDisplayed()  && userIconDropdown.isEnabled();
        }catch (NoSuchElementException e){
            return false;
        }
    }

    public boolean isUserDropdownClickable(WebDriver driver) {
        try{
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait until the dropdown icon is clickable
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(userIconDropdown));

        // Click the dropdown
        dropdown.click();

        // Wait until the dropdown menu becomes visible
        WebElement menu = wait.until(ExpectedConditions.visibilityOf(userDropdownMenu));

        // Return true if the menu is displayed
        return menu.isDisplayed();

    } catch (TimeoutException | ElementClickInterceptedException | StaleElementReferenceException e) {
        return false; // Click failed or menu never appeared
    }
    }

    public boolean isUsernameSectionDisplayed(){
        try {
            return usernameSection.isDisplayed();
         }catch (NoSuchElementException e){
            return false;
        }
    }


    public boolean isUpgradeButtonDisplayed() {
        try {
            return upgradeButton.isDisplayed();
        }catch (NoSuchElementException e){
            return false;
        }
    }

    // Check if displayed
    public boolean isAdminButtonDisplayed() {
        try {
            return adminButton.isDisplayed();
        }catch (NoSuchElementException e){
            return false;
        }
    }
    public boolean isPimButtonDisplayed() {
        try {
            return pimButton.isDisplayed();
        }catch (NoSuchElementException e){
            return false;
        }
    }
    public boolean isLeaveButtonDisplayed() {
        try {
            return leaveButton.isDisplayed();
        }catch (NoSuchElementException e){
            return false;
        }
    }
    public boolean isTimeButtonDisplayed() {
        try {
            return timeButton.isDisplayed();
        }catch (NoSuchElementException e){
            return false;
        }
    }
    public boolean isRecruitmentButtonDisplayed() {
        try {
            return recruitmentButton.isDisplayed();
        }catch (NoSuchElementException e){
            return false;
        }
    }



    }

