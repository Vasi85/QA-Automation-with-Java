package D160921_work;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;

public class CheckThePageForHyperlink {
	WebDriver driver;
	String baseURL;
	public static String status = "passed";

	@Test
	public void CheckForBrokenHyperlink() {
		WebElement hyperlink = driver.findElement(By.xpath("//*[contains(text(), 'Click Here for Broken Link')]"));
		hyperlink.click();
		WebElement errorMessage = driver.findElement(By.xpath("//*[@id='content']//p"));
		String actualResult = errorMessage.getText();
		String expectedResult = "This page returned a 500 status code.";
		if(expectedResult.contains(actualResult)) {
			System.out.println("Hyperlink is valid.");
		} else {
			System.out.println("Hyperlink is NOT valid.");
		}
	}
	


	@BeforeClass
	public void setUp() {
		baseURL = "https://www.demoqa.com/";
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(45, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get(baseURL + "broken");
	}

	@AfterClass
	public void afterClass() {
		// driver.quit();
	}

}
