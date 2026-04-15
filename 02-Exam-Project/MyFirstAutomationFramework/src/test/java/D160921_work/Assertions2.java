package D160921_work;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.testng.annotations.BeforeClass;

import java.util.concurrent.TimeUnit;

//import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
//import Configuration.WaitTypes;

public class  Assertions2 {
	WebDriver driver;
	//WaitTypes wait = new WaitTypes(driver);
	String baseURL;
	
@Test
  public void SoftAssertion() {
	SoftAssert softAssert = new SoftAssert();
	WebElement radioButton1 = driver.findElement(By.xpath("//*[@id='yesRadio']/following-sibling::label"));
	radioButton1.click();
	WebElement message = driver.findElement(By.xpath("//span[@class='text-success']"));
	String actualResult1 = message.getText();
	String expectedResult1 = "Yes";
	
	
	WebElement radioButton2 = driver.findElement(By.xpath("//*[@id='impressiveRadio']/following-sibling::label"));
	radioButton2.click();
	
	String actualResult2 = message.getText();
	String expectedResult2 = "Impressive";
	
	softAssert.assertEquals(actualResult1, expectedResult1);
	softAssert.assertEquals(actualResult2, expectedResult2);
	softAssert.assertAll();
	

  }
  @BeforeClass
  public void setUp() {
	  baseURL = "https://www.demoqa.com/";
	  driver = new ChromeDriver();
	  driver.manage().timeouts().implicitlyWait(45, TimeUnit.SECONDS);
	  driver.manage().window().maximize();
	  driver.get(baseURL + "radio-button");
	  }

  @AfterClass
  public void afterClass() {
	  //driver.quit();
  }

}
