package D160921_work;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;

import java.util.concurrent.TimeUnit;

//import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
//import Configuration.WaitTypes;

public class  RightMouseClick {
	WebDriver driver;
	Actions actions;
	//WaitTypes wait = new WaitTypes(driver);
	String baseURL;
	
@Test
  public void RightClickOperation() {
	WebElement rightClickButton = driver.findElement(By.xpath("//*[@id='rightClickBtn']"));
	actions.contextClick(rightClickButton).perform();
  }
  @BeforeClass
  public void setUp() {
	  baseURL = "https://www.demoqa.com/";
	  driver = new ChromeDriver();
	  actions = new Actions(driver);
	  driver.manage().timeouts().implicitlyWait(45, TimeUnit.SECONDS);
	  driver.manage().window().maximize();
	  driver.get(baseURL + "buttons");
	  }

  @AfterClass
  public void afterClass() {
	  //driver.quit();
  }

}
