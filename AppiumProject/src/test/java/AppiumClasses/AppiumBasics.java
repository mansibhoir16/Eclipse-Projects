package AppiumClasses;

import java.net.URL;

import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class AppiumBasics {
	@Test
	public void AppiumTest() {
		//Create object of andriod driver class
		//Appium code --> Appium Server --> Mobile
		
		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName("Mansiemulator");
		
		AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"),);
		
	}

}
