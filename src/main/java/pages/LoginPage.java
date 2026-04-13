package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    WebDriver driver;

    @FindBy(using = "[placeholder='Username']",how = How.CSS)
    private WebElement usernameField;

    @FindBy(using = "[placeholder='Password']",how = How.CSS)
    private WebElement passwordField;

    @FindBy(using = "[type='submit']",how = How.CSS)
    private WebElement loginButton;

    public LoginPage(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);//intialize webelement

    }
    public void enterUserName(String username){
        usernameField.sendKeys(username);
    }

    public void enterPassword(String password){
       passwordField.sendKeys(password);
    }
    public void clickOnLoginButton(){
     loginButton.click();  }
}

