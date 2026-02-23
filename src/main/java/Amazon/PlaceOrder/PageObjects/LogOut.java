package Amazon.PlaceOrder.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Amazon.PlaceOrder.TestResources.AbstractMethods;

public class LogOut extends AbstractMethods {
	
	WebDriver driver;
	
	public LogOut(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath="//span[text()[normalize-space()='Account & Lists']]")
	WebElement account;
	
	@FindBy(id="nav-flyout-anchor")
	WebElement options;
	
	@FindBy(xpath="//a[@id='nav-item-signout']")
	WebElement signOut;
	
	@FindBy(id="ap_email_login")
	WebElement email;
	
	public void logOutAmazon() {
		
		Actions a = new Actions(driver);
		a.moveToElement(account).build().perform();
		explicitWaitByWebElement(options);
		signOut.click();
		explicitWaitByWebElement(email);
	}

}
