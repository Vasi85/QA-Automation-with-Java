package Configuration;

import java.util.NoSuchElementException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Wait {
	WebDriver driver;

	public Wait(WebDriver driver) {
		this.driver = driver;
	}

	public WebElement waitIsDisplayed(WebElement element) {
		try {
			element.isDisplayed();
		} catch (NoSuchElementException e) {
			throw new RuntimeException("The element is not DISPAYED. Error message" + e);
		}
		return element;
	}

	public WebElement waitIsEnabled(WebElement element) {
		try {
			element.isEnabled();
		} catch (NoSuchElementException e) {
			throw new RuntimeException("The element is not ENABLED. Error message" + e);
		}
		return element;
	}

	public WebElement waitIsSelected(WebElement element) {
		try {
			element.isSelected();
		} catch (NoSuchElementException e) {
			throw new RuntimeException("The element is not SELECTED. Error message" + e);
		}
		return element;
	}
}