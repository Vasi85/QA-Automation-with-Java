package D160921_work;

import org.testng.annotations.Test;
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

public class  UploadFile {
	WebDriver driver;
	//WaitTypes wait = new WaitTypes(driver);
	String baseURL;
/*	
@Test
  public void UploadFileOperation() {
	WebElement uploadFileButton = driver.findElement(By.xpath("//*[@id='uploadFile']"));
	uploadFileButton.sendKeys("C://Users//User//Desktop//test.jpg");

  }
*/
@Test
public void UploadFileOperation() {
	WebElement uploadFileButton = driver.findElement(By.xpath("//*[@id='uploadFile']"));
	uploadFileButton.sendKeys("C://Users//User//Desktop//test.jpg");

}
  @BeforeClass
  public void setUp() {
	  baseURL = "https://www.demoqa.com/";
	  driver = new ChromeDriver();
	  driver.manage().timeouts().implicitlyWait(45, TimeUnit.SECONDS);
	  driver.manage().window().maximize();
	  driver.get(baseURL + "upload-download");
	  }

  @AfterClass
  public void afterClass() {
	  //driver.quit();
  }

}
