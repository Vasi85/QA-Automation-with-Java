package D160921_work;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import Configuration.WaitTypes;

public class  TestLocator {
	WebDriver driver = new ChromeDriver();
	WaitTypes wait = new WaitTypes(driver);
	String baseURL;

	
@Test
  public void searchUsingGoogle() {
	WebElement searchInputTextElement = driver.findElement(By.id("//input[@id='gh-ac']"));
	searchInputTextElement.sendKeys("Quality");
	//clickButton.click();
	
  }
  @BeforeClass
  public void setUp() {
	  baseURL = "https://www.ebay.co.uk/";
	  //driver.manage().window().maximize();
	  driver.get(baseURL);
	  }
}

