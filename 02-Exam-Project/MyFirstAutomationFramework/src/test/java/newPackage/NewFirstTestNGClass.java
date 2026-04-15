package newPackage;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;

public class NewFirstTestNGClass {
	WebDriver driver = new ChromeDriver();
	String baseURL;
	
  @Test
  public void f() {
  }
  @BeforeClass
  public void setUp() { 
	  	baseURL = "https://www.google.com/";
		driver.manage().window().maximize();
		driver.get(baseURL);
  }

  @AfterClass
  public void afterClass() {
	  	driver.quit();
  }

}