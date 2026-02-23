package Amazon.PlaceOrder;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Amazon.PlaceOrder.PageObjects.LogOut;
import Amazon.PlaceOrder.PageObjects.ProductCatalogue;
import Amazon.PlaceOrder.PageObjects.ProductPage;
import Amazon.PlaceOrder.PageObjects.VerifyCart;
import Amazon.PlaceOrder.TestComponents.BaseTest;

public class Watch extends BaseTest {
	
	@Test(dataProvider="getData")
	public void OrderTest(HashMap<String,String> data) {
		
		loginPage.loginToApp(data.get("Email"), data.get("Password"));
		ProductCatalogue productCatalogue = loginPage.searchProduct(data.get("Search"));
		ProductPage productPage = productCatalogue.openProduct(data.get("Product"));
		VerifyCart verifyCart = productPage.addToCart();
		LogOut logOut = verifyCart.verifyProductInCart(data.get("Product"));
		Assert.assertTrue(verifyCart.b);
		logOut.logOutAmazon();
	}
	
	@DataProvider
	public Object[][] getData() throws IOException {
		
		List<HashMap<String,String>> json = jsonToHashMap();
		
		return new Object[][] {{json.get(0)}};
	}

}
