package D160921_work;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
//import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import Configuration.WaitTypes;

public class  ClickButton {
	WebDriver driver = new ChromeDriver();
	WaitTypes wait = new WaitTypes(driver);
	String baseURL;
	
@Test
  public void ClickButton1() {
	WebElement clickButton = driver.findElement(By.xpath("//*[starts-with(text(), 'Click Me')]"));
	clickButton.sendKeys(Keys.ENTER);

  }
  @BeforeClass
  public void setUp() {
	  baseURL = "https://www.demoqa.com/";
	  driver.manage().window().maximize();
	  driver.get(baseURL + "buttons");
	  }

  @AfterClass
  public void afterClass() {
	  //driver.quit();
  }

}