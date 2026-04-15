package D160921_work;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;

public class CheckForDimentions {
	WebDriver driver;
	String baseURL;

	@Test
	public void elementIsVisible() {
		WebElement image = driver.findElement(By.xpath("(//*[contains(text(),'Valid image')]/following-sibling::img)[1]"));
		Dimension result = image.getSize();
		System.out.println(result);
		if(result.height !=0 && result.width !=0)
		{
			System.out.println("The element (image) has some dimension size.");
		} 
		else
		{
			System.out.println("The element (image) has NOT some dimension size.");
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
