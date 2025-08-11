package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import core.BaseClass;
import utility.CommonFunctions;

public class ContactPage extends BaseClass{
	
	CommonFunctions commonUtility = new CommonFunctions();

	@FindBy (xpath = "(//*[text()='Contact'])[1]")
	WebElement contact;
	
	@FindBy (id = "wpforms-161-field_0")
	WebElement name;
	
	public ContactPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void clickContact() {
		commonUtility.clickOnWebElement(contact, 5);
	}
	
	public void enterName() {
		commonUtility.sendKeysTextBox(name, "Dev");
	}

}
