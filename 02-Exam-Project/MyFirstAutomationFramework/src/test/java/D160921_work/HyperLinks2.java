package D160921_work;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;

public class HyperLinks2 {
	WebDriver driver;
	String baseURL;

	@Test
	public void openNewTabInTheBrowser() {
		ArrayList<String> tabs = new ArrayList<String>(driver.getWindowHandles());
		WebElement bodyElement = driver.findElement(By.xpath("//body"));
		bodyElement.sendKeys(Keys.CONTROL + "t");
		
	/*	// Static wait
		try {
			System.out.println("Before Pause");

			Thread.sleep(3000);
			System.out.println("After pause");
		} catch (InterruptedException ie) {
		}*/
		driver.switchTo().window(tabs.get(1));
		/*// Static wait
		try {
			System.out.println("Before Pause");

			Thread.sleep(3000);
			System.out.println("After pause");
		} catch (InterruptedException ie) {
		}*/

		driver.get(baseURL + "text-box");

	}

	@BeforeClass
	public void setUp() {
		baseURL = "https://www.demoqa.com/";
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(45, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get(baseURL + "links");
	}

	@AfterClass
	public void afterClass() {
		// driver.quit();
	}

}
