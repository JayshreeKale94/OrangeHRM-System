package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class SidebarPage {
    WebDriver driver;
    WebDriverWait wait;

    public SidebarPage(WebDriver driver){
        this.driver=driver;
        this.wait=new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public boolean isSidebarMenuClickable(){


        List<WebElement> sideMenu=driver.findElements(By.cssSelector("ul.oxd-main-menu a.oxd-main-menu-item span"));
        System.out.println("Total menus: " +sideMenu.size());

        // Step 1: Get all menu names as Strings
        List<String> menuNames=new ArrayList<>();

        for (WebElement e : sideMenu) {
            menuNames.add(e.getText().trim());
        }
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Step 2: Loop through menu names
        for (String menuName : menuNames) {

            System.out.println("Clicking menu: " + menuNames);
            // Re-find the element each time to avoid stale element
            if (menuName.equals("Dashboard")){
                System.out.println("Session expired. Logging in again...");
                continue;

            }
            else{

                WebElement menu = wait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.xpath("//span[text()='" + menuName + "']/ancestor::a")
                        )
                );

                menu.click();

            }
//            wait.until(ExpectedConditions.visibilityOfElementLocated(
//                    By.xpath("//span[text()='" + menuName + "']")
//            ));
            // go back to sidebar page
            driver.navigate().back();

        }
        return true;
    }



    public boolean isPageOpened(String urlPart) {

        return wait.until(ExpectedConditions.urlContains(urlPart));
    }
}



