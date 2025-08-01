package Utilities;

import java.io.File;

import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
//import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.TakesScreenshot; 
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.Select;
public class ReusableFunctions {
	WebDriver driver;
	 
    public ReusableFunctions(WebDriver driver) {
        this.driver = driver;
    }
// wait for visiblity
    public void waitForElementToBeVisible(WebElement element) {
    	 try {
             WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
             wait.until(ExpectedConditions.visibilityOf(element));
         } catch (Exception e) {
             System.out.println("Error in waitForElementToBeVisible: " + e.getMessage());
         }
    }
    public void waitforclickable(WebElement element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

   //click the element
    public void clickElement(WebElement element) {
    	try {
            waitForElementToBeVisible(element);
            element.click();
        } catch (Exception e) {
            System.out.println("Error in clickElement: " + e.getMessage());
        }
    }

    //enter text
    public void enterText(WebElement element, String text) {
    	try {
            waitForElementToBeVisible(element);
            element.clear();
            element.sendKeys(text);
        } catch (Exception e) {
            System.out.println("Error in enterText: " + e.getMessage());
        }
    }
    //take screenshot
    public void takescreenshot(String path)  {
    	try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(src, new File(path));
        } catch (IOException e) {
            System.out.println("IO Error in takescreenshot: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error in takescreenshot: " + e.getMessage());
        }
    }
    // scroll down
    public void scrolldown(String element)  {
 
    	 try {
             JavascriptExecutor js = (JavascriptExecutor) driver;
             js.executeScript("window.scrollBy(0,2000)");
             Thread.sleep(5000);
             WebElement ele = driver.findElement(By.xpath(element));
             js.executeScript("arguments[0].click();", ele);
         } catch (Exception e) {
             System.out.println("Error in scrolldown: " + e.getMessage());
         }
    }
    //window handling
    public void windowhandling(String element) {
    	 try {
             driver.findElement(By.xpath(element)).click();
             String mainWindow = driver.getWindowHandle();
             Set<String> allWindows = driver.getWindowHandles();

             for (String window : allWindows) {
                 if (!window.equals(mainWindow)) {
                     driver.switchTo().window(window);
                     System.out.println("Switched to new window: " + driver.getTitle());
                 }
             }

             driver.switchTo().window(mainWindow); // Return to original window
         } catch (Exception e) {
             System.out.println("Error in windowhandling: " + e.getMessage());
         }
    }
    // alert handling
    public void alerthandling(String value)  {
    	try {
            Alert alert = driver.switchTo().alert();
            Thread.sleep(4000);
            alert.sendKeys(value);
            alert.accept();
        } catch (Exception e) {
            System.out.println("Error in alerthandling: " + e.getMessage());
        }
    }
    //get title
    public void getTitle() {
        System.out.println( driver.getTitle());;
    }
    // Selects an option from a dropdown by visible text
    public void selectDropdownByText(WebElement dropdownElement, String visibleText) {
        try {
            Select select = new Select(dropdownElement);
            select.selectByVisibleText(visibleText);
        } catch (Exception e) {
            System.out.println("Error in selectDropdownByText: " + e.getMessage());
        }
        
    
    }
 

}

