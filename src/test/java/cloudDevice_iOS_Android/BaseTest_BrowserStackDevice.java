package cloudDevice_iOS_Android;

import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import io.appium.java_client.remote.MobileCapabilityType;
//import utility.Constants;

public class BaseTest_BrowserStackDevice {
	
	
	WebDriver driver;
//	public static final String USERNAME = Constants.BrowserStack_user;
//	public static final String AUTOMATE_KEY = Constants.BrowserStack_key;
//	public static final String URL = "https://charanreddyn_yOgNDh:kiKQXu8xtzq3jEMJR8Xt@hub-cloud.browserstack.com/wd/hub";

	public static final String URL = "https://shaikmohammadkai_oIRx2t:7qUySy27MoYizKHBMYyy@hub-cloud.browserstack.com/wd/hub";

	@BeforeMethod
	public void setUp() throws Exception {

		
		DesiredCapabilities caps = new DesiredCapabilities();


			caps.setCapability(MobileCapabilityType.DEVICE_NAME, "iPhone 12 pro");
			caps.setCapability(MobileCapabilityType.PLATFORM_NAME, "iOS");


			caps.setCapability("appiumVersion", "1.21.0");
			

		
//		caps.setCapability("browserName", "chromium");
		
		caps.setCapability("build", "Cognixia: iOS/Android - v5.0 parallel");
		caps.setCapability("name", "Run on device - NOP comm Test on cloud -iOS/Android");

		driver = new RemoteWebDriver(new URL(URL), caps);
		
		driver.get("https://admin-demo.nopcommerce.com/login?ReturnUrl=%2Fadmin%2F");

	}
	
	@AfterTest
	public void closeSession() throws Exception {
		
		Thread.sleep(5000);
		driver.quit();
	}
	
	
	@Test
	public void testcaseCloud() {
		System.out.println("connection to cloud");
		
	}

}
