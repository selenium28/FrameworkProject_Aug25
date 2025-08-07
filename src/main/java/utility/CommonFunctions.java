package utility;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import core.BaseClass;

public class CommonFunctions extends BaseClass{
	
	/*
	 * This function will use to click on webelement
	 * Para(2): User need to pass 2 parameters - 1 Webelement & 2 wait
	 */
	public void clickOnWebElement(WebElement element, long waitTimeInSecond) {
		WebDriverWait wbwait = new WebDriverWait(driver, Duration.ofSeconds(waitTimeInSecond));
		WebElement elements = null;
		elements = wbwait.until(ExpectedConditions.elementToBeClickable(element));
		elements.click();
	}
	
	/*
	 * This function will use to send the text in textbox
	 * Para(2): User need to pass 2 parameters - 1 Webelement & 2nd Actual text.
	 */
	public void sendKeysTextBox(WebElement element, String text) {
		clickOnWebElement(element, 10);
		element.clear();
		element.sendKeys(text);
	}

}
