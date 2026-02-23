package Amazon.PlaceOrder.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import Amazon.PlaceOrder.PageObjects.LoginPage;

public class BaseTest {
	
	WebDriver driver;
	public LoginPage loginPage;
	
	public void initializeDriver() throws IOException {
		
		Properties prop = new Properties();
		FileInputStream filePath = new FileInputStream(System.getProperty("user.dir")+"//src//main//java//Amazon//PlaceOrder//TestResources//Global.properties");
		prop.load(filePath);
		if(prop.getProperty("browser").equalsIgnoreCase("chrome"))
		{
			driver = new ChromeDriver();
		}
		
		driver.manage().window().maximize();
	}
	
	@BeforeMethod
	public void launchApp() throws IOException {
		
		initializeDriver();
		driver.get("https://www.amazon.in/");
		loginPage = new LoginPage(driver);
		loginPage.navigateToLogin();
		
	}
	
	@AfterMethod
	public void closeBrowser() {
		
		driver.quit();
	}
	
	public List<HashMap<String,String>> jsonToHashMap() throws IOException {
		
		String jsonData = FileUtils.readFileToString(new File(System.getProperty("user.dir")+"//src//test//java//Amazon//PlaceOrder//DataResource//data.json"), StandardCharsets.UTF_8);
		
		ObjectMapper ob = new ObjectMapper();
		List<HashMap<String,String>> data = ob.readValue(jsonData, new TypeReference<List<HashMap<String,String>>> () {});
		return data;
	}
	
	public String getScreenshot(String method, WebDriver driver) throws WebDriverException, IOException {
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		FileUtils.copyFile(ts.getScreenshotAs(OutputType.FILE), new File(System.getProperty("user.dir")+"//screenshot//"+method+".png"));
		return System.getProperty("user.dir")+"//screenshot//"+method+".png";
	}

}
