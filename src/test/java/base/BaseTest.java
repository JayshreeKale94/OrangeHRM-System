package base;

import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.ReadConfigFile;

import java.io.ByteArrayInputStream;
import java.time.Duration;
//for browser launch and close browser before method and after method
public class BaseTest {
    public WebDriver driver ;

    @BeforeMethod
    public void launchBrowser(){

        ReadConfigFile config=new ReadConfigFile();//read Data from Config.properties file

        //Cross Browser Testing
        if(config.fetchProperty().getProperty("Browser").equals("chrome")){
            driver =new ChromeDriver();
        } else if (config.fetchProperty().getProperty("Browser").equals("Firefox")) {
            //if want to open in firefox change key value in config.properties file browser Firefox
            driver =new FirefoxDriver();
        }

        //driver =new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        String url=config.fetchProperty().getProperty("url");
        driver.get(url);
       // driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");


    }
    @AfterMethod
    public void cleanup(ITestResult iTestResult){

        if (iTestResult.getStatus()==ITestResult.FAILURE){
            System.out.println("Test Failed");byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

            Allure.addAttachment("Test Failed", new ByteArrayInputStream(screenshot));
        }else if (iTestResult.getStatus()==ITestResult.SUCCESS){
            System.out.println("Test Passed");
        }
        driver.quit();
    }

}

