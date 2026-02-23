package Amazon.PlaceOrder.PageObjects;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductCatalogue {
	
	WebDriver driver;
	
	public ProductCatalogue(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath="//div[@role='listitem']")
	List<WebElement> productList;
	
	By prodName = By.xpath(".//h2[contains(@class,'base')]/span");
	By prodLink = By.xpath(".//a[contains(@class,'clamp')]");
	
	public ProductPage openProduct(String ProductName) {
		
		for(int i=0; i<productList.size(); i++) {
			
			String name = productList.get(i).findElement(prodName).getText();
			if(name.equalsIgnoreCase(ProductName)) {
				productList.get(i).findElement(prodLink).click();
				break;
			}
		}
		
		Set<String> windows = driver.getWindowHandles();
		Iterator<String> it = windows.iterator();
		String parentId = it.next();
		String childID = it.next();
		
		driver.switchTo().window(childID);
		
		ProductPage productPage = new ProductPage(driver);
		return productPage;
	}

}
