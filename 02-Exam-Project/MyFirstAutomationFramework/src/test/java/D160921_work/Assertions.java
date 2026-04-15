package D160921_work;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;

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
//import Configuration.WaitTypes;

public class  Assertions {
	WebDriver driver;
	//WaitTypes wait = new WaitTypes(driver);
	String baseURL;
	
@Test
  public void RegularAssert() {
	WebElement getElementText = driver.findElement(By.xpath("//*[@id='linkWrapper']//*[contains(text(), 'Following links will open new tab')]"));
	String actualResult = getElementText.getText();
	String expectedResult = "Following links will open new tab";
	
	Assert.assertEquals(actualResult, expectedResult);
	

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
