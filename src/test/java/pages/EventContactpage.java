package pages;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Utilities.ReusableFunctions;

public class EventContactpage {
	WebDriver driver;
	ReusableFunctions rf;
	public EventContactpage(WebDriver driver) {
		this.driver=driver;
		rf=new ReusableFunctions(driver);
		PageFactory.initElements(driver,this);
	}
	
@FindBy(xpath="//a[text()='Contact Us']")
public WebElement Contact;

@FindBy(id="contact_name")
public WebElement name;

@FindBy(id="contact_email")
public WebElement email;

@FindBy(id="contact_subject")
public WebElement subject;

@FindBy(id="contact_message")
public WebElement message;

@FindBy(id="message")
public WebElement send;

@FindBy(id="mesgtab")
public WebElement confrim;


@FindBy(id="contactMessageErr")
public WebElement err;

public void enter_Contactdetails(String Name, String Email, String Subject, String Message) throws InterruptedException {
	
	Thread.sleep(2000);
	rf.clickElement(Contact);
	System.out.println("clicked the element");
	
	rf.waitForElementToBeVisible(name);
	rf.enterText(name, Name);
	rf.enterText(email, Email);
	rf.enterText(subject, Subject);
	rf.enterText(message, Message);
	Thread.sleep(2000);
}
	public void clickSend() throws InterruptedException {
		rf.clickElement(send);
		Thread.sleep(2000);
	}
	public String getConfirmMessage() throws IOException {
	rf.waitForElementToBeVisible(confrim);
		
		String res=confrim.getText();
		//saving a screenshot
	    rf.takescreenshot("src/test/resources/screenshots/confirmMessage.png");
	    System.out.println("Screenshot saved in resources");
		return res;
		
	}
	public String getErrorMessage() {
		rf.waitForElementToBeVisible(err);
			
			String res=err.getText();
			return res;
			
		}
}