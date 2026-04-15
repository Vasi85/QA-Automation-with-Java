package D160921_work;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;


public class  HyperLinks3 {
	WebDriver driver;
	String baseURL;
	
@Test
  public void clickOnDinamicHyperlink() {
	WebElement hyperlinkElement = driver.findElement(By.xpath("//*[@id='dynamicLink']"));
	hyperlinkElement.click();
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
