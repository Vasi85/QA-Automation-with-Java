package Configuration;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;




public class MainMethod {

	WebDriver driver;
	Wait wait = new Wait(driver);

	public MainMethod(WebDriver driver) {
		this.driver = driver;
	}

	public WebElement getElement(String locator, String type) {
		type = type.toLowerCase();
		if (type.equals("id")) {
			System.out.println("Try to find element with locator id" + locator);
			return this.driver.findElement(By.id(locator));
		} else if (type.equals("name")) {
			System.out.println("Try to find element with locator name" + locator);
			return this.driver.findElement(By.name(locator));
		} else if (type.equals("xpath")) {
			System.out.println("Try to find element with locator xpath" + locator);
			return this.driver.findElement(By.xpath(locator));
		} else if (type.equals("className")) {
			System.out.println("Try to find element with locator className" + locator);
			return this.driver.findElement(By.className(locator));
		} else if (type.equals("cssSelector")) {
			System.out.println("Try to find element with locator cssSelector" + locator);
			return this.driver.findElement(By.cssSelector(locator));
		} else if (type.equals("tagName")) {
			System.out.println("Try to find element with locator tagName" + locator);
			return this.driver.findElement(By.tagName(locator));
		} else if (type.equals("linkText")) {
			System.out.println("Try to find element with locator linkText" + locator);
			return this.driver.findElement(By.linkText(locator));
		} else if (type.equals("partialLinkText")) {
			System.out.println("Try to find element with locator partialLinkText" + locator);
			return this.driver.findElement(By.partialLinkText(locator));
		} else {
			System.out.println("Locator type is not supported");
			return null;
		}
	}

	public List<WebElement> getElementList(String locator, String type) {
		type = type.toLowerCase();
		if (type.equals("id")) {
			System.out.println("Try to find element with locator id" + locator);
			return this.driver.findElements(By.id(locator));
		} else if (type.equals("name")) {
			System.out.println("Try to find element with locator name" + locator);
			return this.driver.findElements(By.name(locator));
		} else if (type.equals("xpath")) {
			System.out.println("Try to find element with locator xpath" + locator);
			return this.driver.findElements(By.xpath(locator));
		} else if (type.equals("className")) {
			System.out.println("Try to find element with locator className" + locator);
			return this.driver.findElements(By.className(locator));
		} else if (type.equals("cssSelector")) {
			System.out.println("Try to find element with locator cssSelector" + locator);
			return this.driver.findElements(By.cssSelector(locator));
		} else if (type.equals("tagName")) {
			System.out.println("Try to find element with locator tagName" + locator);
			return this.driver.findElements(By.tagName(locator));
		} else if (type.equals("linkText")) {
			System.out.println("Try to find element with locator linkText" + locator);
			return this.driver.findElements(By.linkText(locator));
		} else if (type.equals("partialLinkText")) {
			System.out.println("Try to find element with locator partialLinkText" + locator);
			return this.driver.findElements(By.partialLinkText(locator));
		} else {
			System.out.println("Locator type is not supported");
			return null;

		}
	}

	public boolean isElementPresent(String locator, String type) {
		List<WebElement> elementList = getElementList(locator, type);
		int size = elementList.size();

		if (size > 0) {
			return true;
		} else {
			return false;
		}

	}
	
	/**
	 * This method is using for opening a new tab in the browser and navigate to destination URL address.
	 * 
	 * @param browserWindow			-provide a browser tab number where we want to switch
	 * @param url					-provide a destination URL address
	 * @param actualResult			-provide and element. The getText method will be used over it. This will be used for actual result
	 * 
	 */
	
	public void openNewBrowserTab(int browserWindow, String url, WebElement element) {
		String methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		String className = this.getClass().getSimpleName();

		try {
			((JavascriptExecutor) driver).executeScript("window.open();");
			ArrayList<String> tabs = new ArrayList<String>(driver.getWindowHandles());
			driver.switchTo().window(tabs.get(browserWindow));
			driver.get(url);
			WebElement webElement = wait.waitIsDisplayed(element);
			boolean actualResult = webElement.isDisplayed();
			if (actualResult = false) {
				System.out.println("The element \""+webElement+"\" is NOT displayed.");
			}
			
		} catch (Exception e) {
			System.out.println("The operation is not completed. Please review the '" + methodName + "'method from '"
					+ className + "'class. Error message:" + e);
		}
	}
	
	/**
	 * This method is using for opening a new tab in the browser and navigate to destination URL address.
	 * 
	 * @param text					-provide a data for filling the input text element
	 * @param element				-provide an element. The element should be input text element
	 * 
	 */
	
	public void fillWithText(String text, WebElement element) {
		String methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		String className = this.getClass().getSimpleName();

		try {
			WebElement webElement = wait.waitIsDisplayed(element);
			webElement.sendKeys(text);
			String actualResult = webElement.getAttribute("value");
			Assert.assertEquals(actualResult, text);
		
		} catch (Exception e) {
			System.out.println("The operation is not completed. Please review the '" + methodName + "'method from '"
					+ className + "'class. Error message:" + e);
		}
	}
	
	/**
	 * This method is using for opening a new tab in the browser and navigate to destination URL address.
	 * 
	 * @param url					-provide a destination URL
	 * @param element				-provide an element. The element should be input text element
	 * 
	 */
	
	public void navigateUrl(String url, WebElement element) {
		String methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		String className = this.getClass().getSimpleName();

		try {
			driver.get(url);
			WebElement webElement = wait.waitIsDisplayed(element);
			boolean actualResult = webElement.isDisplayed();
			if (actualResult = false) {
				System.out.println("The element \""+webElement+"\" is NOT displayed.");
			}
	
			
		} catch (Exception e) {
			System.out.println("The operation is not completed. Please review the '" + methodName + "'method from '"
					+ className + "'class. Error message:" + e);
		}
	}
	
     /**
	 * This method is using for opening a new tab in the browser and navigate to destination URL address.
	 * 
	 * @param element				-provide an element. The element should be check box or radio button.The element will be click
	 * 
	 */
	
	public void clickCheckRadioButton(WebElement element) {
		String methodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		String className = this.getClass().getSimpleName();

		try {
			WebElement webElement = wait.waitIsDisplayed(element);
			if(webElement.isEnabled()) {
			webElement.click();
			} else {
				System.out.println("The element: \"" +element+"\" is disables and can't be clicked.");
			}
			
		} catch (Exception e) {
			System.out.println("The operation is not completed. Please review the '" + methodName + "'method from '"
					+ className + "'class. Error message:" + e);
		}
	
	}
}     

