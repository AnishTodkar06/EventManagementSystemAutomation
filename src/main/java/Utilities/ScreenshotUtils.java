
package Utilities;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtils {

    public static void takeScreenshot(WebDriver driver, String scenarioName) {
        try {
            // Create folder if not exists
            String dirPath = "src/test/resources/screenshots/";
            File dir = new File(dirPath);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            // Format: Booking_InvalidEmail_20250723_154512.png
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String filePath = dirPath + scenarioName + "_" + timestamp + ".png";

            // Capture screenshot
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(src, new File(filePath));

            System.out.println(" Screenshot saved: " + filePath);
        } catch (IOException e) {
            System.err.println(" Screenshot save failed: " + e.getMessage());
        } catch (Exception e) {
            System.err.println(" Screenshot capture error: " + e.getMessage());
        }
    }
}




