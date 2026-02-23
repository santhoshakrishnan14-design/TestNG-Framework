package Amazon.PlaceOrder.PageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Amazon.PlaceOrder.TestResources.AbstractMethods;

public class VerifyCart extends AbstractMethods {

	WebDriver driver;
	public boolean b;

	public VerifyCart(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//h4[contains(@class,'normal')]//span[contains(@class,'cut')]")
	List<WebElement> cartProductName;

	public LogOut verifyProductInCart(String Product) {

		b = false;
		navigatetoCart();
		for (int i = 0; i < cartProductName.size(); i++) {
			String name = cartProductName.get(i).getText().split("Titan ")[1];
			if (name.equalsIgnoreCase(Product)) {
				b = true;
				break;
			}
		}

		LogOut logOut = new LogOut(driver);
		return logOut;
	}
}
