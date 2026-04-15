package D160921_work;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;

public class  NoWaits {
	WebDriver driver = new ChromeDriver();
	String baseURL;
	
@Test
  public void searchUsingGoogle() {
	WebElement searchInputTextElement = driver.findElement(By.name("q"));
	searchInputTextElement.sendKeys("Quality Assurance");
  }
  @BeforeClass
  public void setUp() {
	  baseURL = "https://www.google.com/";
	  driver.manage().window().maximize();
	  driver.get(baseURL);
	  }

  @AfterClass
  public void afterClass() {
	  //driver.quit();
  }

}
