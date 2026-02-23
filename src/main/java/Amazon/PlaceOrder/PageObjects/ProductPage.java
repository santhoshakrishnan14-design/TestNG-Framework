package Amazon.PlaceOrder.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Amazon.PlaceOrder.TestResources.AbstractMethods;

public class ProductPage extends AbstractMethods{
	
	WebDriver driver;

	public ProductPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@title='Add to Shopping Cart']")
	WebElement addToCart;
	
	@FindBy(id="attach-warranty-close-icon")
	WebElement closeWarranty;
	
	@FindBy(xpath="//h1[contains(text(),'Added to cart')]")
	WebElement verifyAdd;
	
	public VerifyCart addToCart() {
		
		explicitWaitByWebElement(addToCart);
		addToCart.click();
		explicitWaitByWebElement(closeWarranty);
		closeWarranty.click();
		explicitWaitByWebElement(verifyAdd);
		VerifyCart verifyCart = new VerifyCart(driver);
		return verifyCart;
	}
}
