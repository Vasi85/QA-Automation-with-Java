package D160921_work;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;


public class  DropDown1 {
	WebDriver driver = new ChromeDriver();
	String baseURL;
	
@Test
  public void selectDropDownListByClickingOnTheEement() {
	WebElement dropDownList = driver.findElement(By.xpath("//*[@id='oldSelectMenu']"));
	dropDownList.click();
	WebElement dropDownListValue = driver.findElement(By.xpath("//*[@id='oldSelectMenu']/option[@value='4']"));
	dropDownListValue.click();
	WebElement ChangeFocus = driver.findElement(By.xpath("//*[contains(text(), 'Old Style Select Menu')]"));
	ChangeFocus.click();
	

  }
  @BeforeClass
  public void setUp() {
	  baseURL = "https://www.demoqa.com/";
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
	  driver.get(baseURL + "select-menu");
	  }

  @AfterClass
  public void afterClass() {
	  //driver.quit();
  }

}