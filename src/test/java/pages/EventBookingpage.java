package pages;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Utilities.ReusableFunctions;

public class EventBookingpage {
    WebDriver driver;
    ReusableFunctions rf;

    public EventBookingpage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        rf = new ReusableFunctions(driver);
    }

    @FindBy(xpath = "//a[text()='Booking']")
    public WebElement Book;

    @FindBy(id = "firstName")
    public WebElement fname;

    @FindBy(id = "lastName")
    public WebElement lname;

    @FindBy(id = "phoneNo")
    public WebElement mobile;

    @FindBy(id = "emaiId")  // Assuming the typo in ID is correct as per the application
    public WebElement email;

    @FindBy(id = "eventType")
    public WebElement type;

    @FindBy(id = "eventDate")
    public WebElement date;

    @FindBy(id = "eventTime")
    public WebElement time;

    @FindBy(id = "guestCount")
    public WebElement count;

    @FindBy(id = "vegFood")
    public WebElement veg;

    @FindBy(id = "nonVegFood")
    public WebElement nonveg;

    @FindBy(id = "address")
    public WebElement addr;

    @FindBy(id = "city")
    public WebElement city;

    @FindBy(id = "pincode")
    public WebElement pin;

    @FindBy(id = "eventDetail")
    public WebElement details;

    @FindBy(id = "book-now")
    public WebElement bookNowButton;

    @FindBy(xpath = "//button[text()='Reset']")
    public WebElement resetButton;

    @FindBy(id = "bookingconfirm")
    public WebElement confirmMessage;

    @FindBy(id = "ttab")
    public WebElement tableDetails;

    @FindBy(id = "fnameErr")
    public WebElement fnameErr;

    public void fillBookingForm(String firstName, String lastName, String phone, String emailId,
                                String eventType, String eventDate, String eventTime, String guestCount,
                                String serviceType, String address, String cityName, String pincode, String info)
            throws InterruptedException {

        rf.clickElement(Book);
        Thread.sleep(2000);

        rf.waitForElementToBeVisible(fname);
        if (firstName != null && !firstName.isEmpty()) rf.enterText(fname, firstName);
        if (lastName != null && !lastName.isEmpty()) rf.enterText(lname, lastName);
        if (phone != null && !phone.isEmpty()) rf.enterText(mobile, phone);
        if (emailId != null && !emailId.isEmpty()) rf.enterText(email, emailId);
        if (eventType != null && !eventType.isEmpty()) rf.selectDropdownByText(type, eventType);
        if (eventDate != null && !eventDate.isEmpty()) rf.enterText(date, eventDate);
        if (eventTime != null && !eventTime.isEmpty()) rf.enterText(time, eventTime);
        if (guestCount != null && !guestCount.isEmpty()) rf.enterText(count, guestCount);

        if (serviceType != null && !serviceType.isEmpty()) {
            if (serviceType.equalsIgnoreCase("veg")) rf.clickElement(veg);
            else if (serviceType.equalsIgnoreCase("nonveg")) rf.clickElement(nonveg);
        }

        if (address != null && !address.isEmpty()) rf.enterText(addr, address);
        if (cityName != null && !cityName.isEmpty()) rf.selectDropdownByText(city, cityName);
        if (pincode != null && !pincode.isEmpty()) rf.enterText(pin, pincode);
        if (info != null && !info.isEmpty()) rf.enterText(details, info);
    }

    public void clickBookNow() {
        rf.clickElement(bookNowButton);
    }

    public void clickReset() {
        rf.clickElement(resetButton);
    }

    public String getConfirmationMessage() throws IOException {
        rf.waitForElementToBeVisible(confirmMessage);
        String message = confirmMessage.getText();
        System.out.println(tableDetails.getText());
        return message;
    }

    public void enterInvalidEmail(String emailId) {
        if (emailId != null && !emailId.isEmpty()) {
            rf.enterText(email, emailId);
        }
    }

    public void enterInvalidCount(String guest) {
        if (guest != null && !guest.isEmpty()) {
            rf.enterText(count, guest);
        }
    }

    public String getValidationError() {
        return fnameErr.getText().trim();
    }

    public boolean areAllFieldsCleared() {
        return fname.getAttribute("value").isEmpty() &&
               lname.getAttribute("value").isEmpty() &&
               mobile.getAttribute("value").isEmpty() &&
               email.getAttribute("value").isEmpty() &&
               date.getAttribute("value").isEmpty() &&
               time.getAttribute("value").isEmpty() &&
               count.getAttribute("value").isEmpty() &&
               addr.getAttribute("value").isEmpty() &&
               pin.getAttribute("value").isEmpty() &&
               details.getAttribute("value").isEmpty();
    }
}
