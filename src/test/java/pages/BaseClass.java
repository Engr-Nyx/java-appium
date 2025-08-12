	package pages	;
	
	import java.net.URI;
	import java.net.URL;
	
	import org.openqa.selenium.remote.DesiredCapabilities;
	import org.testng.annotations.AfterTest;
	import org.testng.annotations.BeforeTest;
	
	import io.appium.java_client.android.AndroidDriver;
	import io.appium.java_client.remote.MobileCapabilityType;
	
	public class BaseClass {
	
	    protected AndroidDriver driver;
	
	    @BeforeTest
	    public void capabilitiesConfigurations() {
	        try {
	            DesiredCapabilities capabilities = new DesiredCapabilities();
	            capabilities.setCapability(MobileCapabilityType.PLATFORM_NAME, "ANDROID");
	            capabilities.setCapability(MobileCapabilityType.PLATFORM_VERSION, "15");
	            capabilities.setCapability(MobileCapabilityType.DEVICE_NAME, "Infinix X6871");
	            capabilities.setCapability(MobileCapabilityType.UDID, "124322552Q100460");
	            capabilities.setCapability(MobileCapabilityType.NEW_COMMAND_TIMEOUT, 60);
	            capabilities.setCapability("appPackage", "com.android.chrome");
	            capabilities.setCapability("appActivity", "com.google.android.apps.chrome.Main");
	            capabilities.setCapability(MobileCapabilityType.AUTOMATION_NAME, "UiAutomator2"); 	
	            capabilities.setCapability("noReset", true);

	            URI uri = URI.create("http://127.0.0.1:4723");
	            URL url = uri.toURL();

	            driver = new AndroidDriver(url, capabilities);
	        } catch (Exception e) {
	            System.out.println("Error: " + e.getMessage());
	            e.printStackTrace();
	        }
	    }

	
	    @AfterTest
	    public void stopExecutions() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	}
