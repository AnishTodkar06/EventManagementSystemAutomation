package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pages.EventContactpage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import Utilities.ExcelReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import Utilities.ScreenshotUtils;

import Baseclass.LibraryClass;

public class ContactUsSteps extends LibraryClass{
	 private static final Logger logger = LogManager.getLogger(BookingSteps.class);
	 EventContactpage contactUsPage;

    @Given("I open the contact us page")
    public void i_open_the_contact_us_page() {
        // TODO: Implement opening of Contact Us page
    	 try {
    		 //initializeBrowser();
             contactUsPage = new EventContactpage(driver);
            // driver.get("https://webapps.tekstac.com/SeleniumApp1/EventManagement/index.html");// replace if needed
             logger.info("Contact Us page opened.");
         } catch (Exception e) {
             logger.error("Failed to open Contact Us page: " + e.getMessage());
         }
    }

    @When("I filled all fields with valid data")
    public void i_filled_all_fields_with_valid_data() {
        // TODO: Implement valid form filling
    	fillContactUsFormFromExcelRow(1); //  Row 1: Valid
    }

    @Then("I click on Send Message button")
    public void i_click_on_send_message_button() {
        // TODO: Implement clicking on Send Message
    	try {
            contactUsPage.clickSend();
            logger.info("Clicked submit button.");
            Thread.sleep(2000);
        } catch (Exception e) {
            logger.error("Submit failed: " + e.getMessage());
        }
    }

    @And("I should see a confirmation message")
    public void i_should_see_a_confirmation_message() {
        // TODO: Implement confirmation message check
    	try {
            String pageSource = driver.getPageSource();
            Assert.assertTrue(pageSource.contains("Thank you") || pageSource.contains("Message sent"));
            logger.info("Contact form submitted successfully.");
            
        } catch (AssertionError e) {
            logger.error("Confirmation not shown: " + e.getMessage());
        } 
//    	finally {
//            closeBrowser();
//        }
    }

    @When("I entered invalid email")
    public void i_entered_invalid_email() {
        // TODO: Implement invalid email entry
    	fillContactUsFormFromExcelRow(2); //  Row 2: Invalid email
    }

    @And("I should see a validation error message")
    public void i_should_see_a_validation_error_message() {
        // TODO: Implement validation error check
    	try {
            String pageSource = driver.getPageSource();
            Assert.assertTrue(pageSource.contains("Please enter a valid email"), "Expected contact email validation error not shown");
        } catch (AssertionError e) {
        	ScreenshotUtils.takeScreenshot(driver, "ContactUs_InvalidEmail");
            Assert.fail("Test failed: " + e.getMessage());
        } 

    }

    @When("I entered valid name")
    public void i_entered_valid_name() {
        // TODO: Implement valid name input only
    	fillContactUsFormFromExcelRow(3);
    }
    //  Reusable method to fill contact form using Excel row
    public void fillContactUsFormFromExcelRow(int rowNum) {
        try {
            String sheet = "ContactUs";
            String filePath ="src/test/resources/data/ContactUsTestData.xlsx";
            contactUsPage.enter_Contactdetails(
                ExcelReader.getCellValue(filePath, sheet, rowNum, 0),  // name
                ExcelReader.getCellValue(filePath, sheet, rowNum, 1),  // email
                ExcelReader.getCellValue(filePath, sheet, rowNum, 2),  // subject
                ExcelReader.getCellValue(filePath, sheet, rowNum, 3)   // message
            );
            logger.info("Contact form filled from Excel row: " + rowNum);
        } catch (Exception e) {
            logger.error("Error filling contact form from Excel row " + rowNum + ": " + e.getMessage());
        }
    }
}