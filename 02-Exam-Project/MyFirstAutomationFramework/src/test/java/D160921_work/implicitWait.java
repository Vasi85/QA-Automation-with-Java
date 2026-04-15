package D160921_work;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;

import java.util.concurrent.TimeUnit;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.testng.annotations.AfterClass;

public class  implicitWait {
	WebDriver driver = new ChromeDriver();
	String baseURL;
	
	
@Test
  public void fluentWait() {
	@SuppressWarnings("deprecation")
	Wait<WebDriver> wait = new FluentWait<WebDriver>(driver).withTimeout(30, TimeUnit.MILLISECONDS)
		.pollingEvery(5, TimeUnit.SECONDS).ignoring(NoSuchElementException.class);
		
	WebElement fullName = wait.until(new Function<WebDriver, WebElement>(){
		public WebElement apply(WebDriver driver) {
			return driver.findElement(By.id("userName"));
		}
	});
	fullName.sendKeys("Tester Testerov");
  }

@BeforeClass
  public void setUp() {
	  baseURL = "https://www.demoqa.com/";
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(10, TimeUnit.MINUTES);
	  driver.get(baseURL + "text-box");
	  }

  @AfterClass
  public void afterClass() {
	  //driver.quit();
  }

}
