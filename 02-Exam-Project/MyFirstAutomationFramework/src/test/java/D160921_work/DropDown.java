package D160921_work;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.AfterClass;


public class  DropDown {
	WebDriver driver = new ChromeDriver();
	String baseURL;
	
@Test
  public void selectDropDownListByText() {
	Select dropDownListName = new Select(driver.findElement(By.xpath("//*[@id='oldSelectMenu']")));
	dropDownListName.selectByVisibleText("Yellow");
	//dropDownListName.selectByIndex(1);
	//dropDownListName.deselectByValue("value");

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