package test;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import core.BaseClass;
import pages.ContactPage;
import pages.LoginPage;

public class TestCasesExecution extends BaseClass{

	LoginPage objLoginPage;
	ContactPage objContactPage;

	@BeforeTest
	public void start() {
		setup();
	}
	
	@Test
	public void loginTest() {
		objLoginPage = new LoginPage();
		objLoginPage.loginMethod();
		
		String logoutPageTitle = "Logged In Successfully | Practice Test Automation";
		Assert.assertEquals(logoutPageTitle, driver.getTitle(), "Title is not matched");
	}
	
	@Test (dependsOnMethods = "loginTest")
	public void contactTest() {
		objContactPage = new ContactPage();
		objContactPage.clickContact();
		objContactPage.enterName();
	}

	@AfterTest
	public void stop() {
		teardown();
	}

}
