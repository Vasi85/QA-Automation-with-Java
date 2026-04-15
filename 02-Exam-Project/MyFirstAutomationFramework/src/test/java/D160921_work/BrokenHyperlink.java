package D160921_work;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import java.util.concurrent.TimeUnit;
//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import Configuration.MainMethod;


public class BrokenHyperlink {
	private WebDriver driver;
	private String baseURL;
	private MainMethod mainMethod;
	
	

	@Test
	public void CheckForBrokenHyperlink() {
		boolean validResult = mainMethod.isElementPresent("(//*[contains(text(), 'Valid image')]/following-sibling::img)[1]", "xpath");
		System.out.println("The result is:" + validResult);
		boolean negativeResult = mainMethod.isElementPresent("(//*[contains(text(), 'Valid image')]/following-sibling::img)[3]", "xpath");
		System.out.println("The result is:" + negativeResult);

	}


	@BeforeClass
	public void setUp() {
		baseURL = "https://www.demoqa.com/";
		driver = new ChromeDriver();
		mainMethod = new MainMethod(driver);
		driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get(baseURL + "broken");
	}

	@AfterClass
	public void afterClass() {
		// driver.quit();
	}

}
