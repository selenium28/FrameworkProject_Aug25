package core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {
	
	public static WebDriver driver;
	
	public static void setup() {
		try {
			WebDriver driver = new ChromeDriver();
			driver.get("https://practicetestautomation.com/practice-test-login/");
			driver.manage().window().maximize();
			System.out.println("Browser launced");
			
		} catch (Exception e) {
			System.out.println("Error while launching the browser" +e.getMessage());
			e.printStackTrace();
		}
	}
	
	public static void teardown() {
		try {
			if (driver !=null) {
				driver.quit();
			}
		} catch (Exception e) {
			System.out.println("Error while closing the browser" +e.getMessage());
			e.printStackTrace();
		}
		
		
	}

}
