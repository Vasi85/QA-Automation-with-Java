package D160921_work;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;

import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

//import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;


public class  HyperLinks {
	WebDriver driver;
	String baseURL;
	
@Test
  public void SwichBrowserTab() {
	WebElement hyperlinkElement = driver.findElement(By.xpath("//*[@id='simpleLink']"));
	hyperlinkElement.click();
	ArrayList<String> tabs = new ArrayList<String>(driver.getWindowHandles());
	driver.switchTo().window(tabs.get(1));
	String actualUrl = driver.getCurrentUrl();
	String expectedUrl = "https://www.demoqa.com/";
	Assert.assertEquals(actualUrl, expectedUrl);
	//Static wait
	try {
		System.out.println("Before Pause");
		Thread.sleep(3000);
		System.out.println("After pause");
	} catch (InterruptedException ie) {
		
	}
	driver.close();
	driver.switchTo().window(tabs.get(0));
	String currentUrl = driver.getCurrentUrl();
	System.out.println(currentUrl);
	
	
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
	  //driver.quit();
  }

}
