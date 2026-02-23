package Amazon.PlaceOrder.TestResources;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Amazon.PlaceOrder.PageObjects.ProductCatalogue;

public class AbstractMethods {
	
	WebDriver driver;
	
	public AbstractMethods(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath="//span[text()[normalize-space()='Account & Lists']]")
	WebElement account;
	
	@FindBy(xpath="//a[@id='nav-cart']")
	WebElement cart;
	
	@FindBy(xpath="//div[@class='a-column a-span12']/h2")
	WebElement verifyCart;
	
	public void explicitWaitByWebElement(WebElement element) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(element));
		
	}
	
	public void navigateToLogin() {
		
		explicitWaitByWebElement(account);
		account.click();
		}
	
	public void navigatetoCart() {
		
		cart.click();
		explicitWaitByWebElement(verifyCart);
	}


}
