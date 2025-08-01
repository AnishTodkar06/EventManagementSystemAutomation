package stepDefinitions;

import io.cucumber.java.en.*;
import pages.EventBookingpage;
import Baseclass.LibraryClass;
import Utilities.ExcelReader;
import Utilities.ScreenshotUtils;



import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

//import java.io.IOException;
public class BookingSteps extends LibraryClass {

    private static final Logger logger = LogManager.getLogger(BookingSteps.class);
    EventBookingpage booking;

    @Given("I open the booking form page")
    public void i_open_the_booking_form_page() {
        try {
            //initializeBrowser();
            booking = new EventBookingpage(driver);
            //driver.get("https://webapps.tekstac.com/SeleniumApp1/EventManagement/index.html");
            logger.info("Opened booking form page");
        } catch (Exception e) {
            logger.error("Failed to open booking form page: " + e.getMessage());
            Assert.fail("Error in opening booking form");
        }
    }

    @When("I enter booking details with valid data")
    public void i_enter_booking_details_with_valid_data() {
        try {
            fillBookingFormFromExcelRow(1);
            booking.clickBookNow();
        } catch (Exception e) {
            logger.error("Failed to enter valid booking details: " + e.getMessage());
            Assert.fail("Error in entering valid data");
        }
    }

    @Then("I submit the booking form")
    public void i_submit_the_booking_form() {
        try {
            //booking.clickBookNow();
            logger.info("Clicked Book Now");
        } catch (Exception e) {
            logger.error("Failed to click Book Now: " + e.getMessage());
            Assert.fail("Error in submitting form");
        }
    }

    @And("I must see booking confirmed message")
    public void i_must_see_booking_confirmed_message() {
        try {
            String msg = booking.getConfirmationMessage();
            Assert.assertTrue(msg.toLowerCase().contains("confirmed") || msg.toLowerCase().contains("success"));
            logger.info("Confirmation validated: " + msg);
        } catch (Exception e) {
        	ScreenshotUtils.takeScreenshot(driver, "Booking_ConfirmMessage");
            logger.error("Failed to validate confirmation: " + e.getMessage());
            Assert.fail("Booking confirmation not received");
        } 
    }
    
    @When("I entered booking details with invalid email")
    public void i_entered_booking_details_with_invalid_email() {
        try {
            fillBookingFormFromExcelRow(2);
            booking.clickBookNow();
            // Take screenshot after submit
            ScreenshotUtils.takeScreenshot(driver, "Booking_InvalidEmail");
        } catch (Exception e) {
            ScreenshotUtils.takeScreenshot(driver, "Booking_InvalidEmail_Error");
            logger.error("Failed to enter invalid email: " + e.getMessage());
            Assert.fail("Error in invalid email input");
        }
    }



    @And("I must see validation error message")
    public void i_must_see_validation_error_message() {
        try {
            String error = booking.getValidationError();
            Assert.assertTrue(error.toLowerCase().contains("valid"));
            logger.info("Email validation error shown: " + error);
        } catch (Exception e) {
            logger.error("Failed to validate error message: " + e.getMessage());
            Assert.fail("Validation error not shown");
        } 
    }

    @When("I entered booking details with invalid guest count")
    public void i_entered_booking_details_with_invalid_guestcount() {
        try {
            fillBookingFormFromExcelRow(3);
            booking.clickBookNow();
            // Take screenshot after submit
            ScreenshotUtils.takeScreenshot(driver, "Booking_InvalidGuestCount");
        } catch (Exception e) {
            ScreenshotUtils.takeScreenshot(driver, "Booking_InvalidGuestCount_Error");
            logger.error("Failed to enter invalid guest count: " + e.getMessage());
            Assert.fail("Invalid guest count input failed");
        }
    }


    
   
    @When("I entered booking details with invalid first name")
    public void i_entered_booking_details_with_invalid_firstname() {
        try {
            fillBookingFormFromExcelRow(4);
            booking.clickBookNow();
            // Take screenshot after submit
            ScreenshotUtils.takeScreenshot(driver, "Booking_InvalidFirstName");
        } catch (Exception e) {
            ScreenshotUtils.takeScreenshot(driver, "Booking_InvalidFirstName_Error");
            logger.error("Failed to enter invalid first name: " + e.getMessage());
            Assert.fail("Invalid first name input failed");
        }
    }



    private void fillBookingFormFromExcelRow(int rowNum) {
        try {
            String filePath = System.getProperty("user.dir") + "/src/test/resources/data/BookingTestData.xlsx";
            String sheet = "Booking";
            booking = new EventBookingpage(driver);
            booking.fillBookingForm(
                ExcelReader.getCellValue(filePath, sheet, rowNum, 0),
                ExcelReader.getCellValue(filePath, sheet, rowNum, 1),
                ExcelReader.getCellValue(filePath, sheet, rowNum, 2),
                ExcelReader.getCellValue(filePath, sheet, rowNum, 3),
                ExcelReader.getCellValue(filePath, sheet, rowNum, 4),
                ExcelReader.getCellValue(filePath, sheet, rowNum, 5),
                ExcelReader.getCellValue(filePath, sheet, rowNum, 6),
                ExcelReader.getCellValue(filePath, sheet, rowNum, 7),
                ExcelReader.getCellValue(filePath, sheet, rowNum, 8),
                ExcelReader.getCellValue(filePath, sheet, rowNum, 9),
                ExcelReader.getCellValue(filePath, sheet, rowNum, 10),
                ExcelReader.getCellValue(filePath, sheet, rowNum, 11),
                ExcelReader.getCellValue(filePath, sheet, rowNum, 12)
            );
        } catch (Exception e) {
            logger.error("Failed to fill form from Excel row " + rowNum + ": " + e.getMessage());
            throw new RuntimeException("Excel data extraction failed for row: " + rowNum);
        }
    }
    
}