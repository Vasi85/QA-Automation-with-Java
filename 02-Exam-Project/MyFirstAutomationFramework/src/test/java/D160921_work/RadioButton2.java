package D160921_work;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
//import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import Configuration.WaitTypes;

public class  RadioButton2 {
	WebDriver driver = new ChromeDriver();
	WaitTypes wait = new WaitTypes(driver);
	String baseURL;
	
@Test
  public void checkIfRadioButtonIsClicable2() {
	WebElement checkIfRadioButtonIsClicable = driver.findElement(By.xpath("//*[@id='yesRadio']"));
	String checkRadioButton = checkIfRadioButtonIsClicable.getAttribute("disabled");
	WebElement radioButton = driver.findElement(By.xpath("//*[@id='yesRadio']/following-sibling::label"));
	if (checkRadioButton == "true") {
		System.out.println("Checkbox can be clicked.");
		radioButton.click();
	} else {
		System.out.println("Checkbox is disabled and cannt be clicked.");
	}
  }

  @BeforeClass
  public void setUp() {
	  baseURL = "https://www.demoqa.com/";
	  driver.manage().window().maximize();
	  driver.get(baseURL + "radio-button");
	  }

  @AfterClass
  public void afterClass() {
	  //driver.quit();
  }

}
