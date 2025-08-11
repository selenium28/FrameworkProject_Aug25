package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import core.BaseClass;
import utility.CommonFunctions;

public class LoginPage extends BaseClass{
	//	POM - Page object model design pattern
	//	Page Factory - 

	CommonFunctions commonUtility = new CommonFunctions();

	@FindBy(id = "username")
	WebElement userName;

	@FindBy(id = "password")
	WebElement password;

	@FindBy(id = "submit")
	WebElement SubmitButton;

	public LoginPage() {
		PageFactory.initElements(driver, this);

	}

	public void loginMethod() {

		commonUtility.sendKeysTextBox(userName, "student");
		commonUtility.sendKeysTextBox(password, "Password123");
		commonUtility.clickOnWebElement(SubmitButton, 5);
		System.out.println("Submit button clicked");

	}

}
