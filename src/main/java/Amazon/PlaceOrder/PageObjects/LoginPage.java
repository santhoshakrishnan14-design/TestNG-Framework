package Amazon.PlaceOrder.PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Amazon.PlaceOrder.TestResources.AbstractMethods;

public class LoginPage extends AbstractMethods {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="ap_email_login")
	WebElement email;
	
	@FindBy(className="a-button-input")
	WebElement continueButton;
	
	@FindBy(xpath="//input[@id='ap_password']")
	WebElement password;
	
	@FindBy(id="signInSubmit")
	WebElement signIn;
	
	@FindBy(id="twotabsearchtextbox")
	WebElement searchBox;
	
	@FindBy(id="nav-search-submit-button")
	WebElement searchButton;
	
	@FindBy(xpath="//h2/span[text()='\"titan watch\"']")
	WebElement searchVerify;
	
	
	public void loginToApp(String mail, String pass) {
		
		explicitWaitByWebElement(email);
		email.sendKeys(mail);
		continueButton.click();
		password.sendKeys(pass);
		signIn.click();
		
	}
	
	public ProductCatalogue searchProduct(String product) {
		
		searchBox.sendKeys(product);
		searchButton.click();
		explicitWaitByWebElement(searchVerify);
		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		return productCatalogue;
	}

	


}
